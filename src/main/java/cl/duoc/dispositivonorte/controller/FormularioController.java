package cl.duoc.dispositivonorte.controller;

import cl.duoc.dispositivonorte.model.Cliente;
import cl.duoc.dispositivonorte.model.Dispositivo;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import cl.duoc.dispositivonorte.model.Notebook;
import cl.duoc.dispositivonorte.model.Tablet;

public class FormularioController {

    @FXML private Label lblTituloFormulario;
    @FXML private ComboBox<String> cmbTipoCliente;
    @FXML private ComboBox<Cliente> cmbClientesRegistrados;
    @FXML private TextField txtRutCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtTelefonoCliente;

    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAlmacenamiento;

    @FXML private RadioButton rbNotebook;
    @FXML private RadioButton rbTablet;
    @FXML private TextField txtProcesador;
    @FXML private CheckBox chkPantallaTactil;
    @FXML private TextField txtTamanioPantalla;
    @FXML private CheckBox chkTieneLapiz;

    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;
    @FXML private Label lblMensaje;

    private Dispositivo dispositivoEditar;

    @FXML
    public void initialize() {
        // Agrupar los RadioButton para que solo se pueda elegir uno
        ToggleGroup grupoTipo = new ToggleGroup();
        rbNotebook.setToggleGroup(grupoTipo);
        rbTablet.setToggleGroup(grupoTipo);

        // Detectar cuando se selecciona un tipo de dispositivo
        rbNotebook.selectedProperty().addListener((obs, anterior, actual) ->
                habilitarCamposPorTipo());

        rbTablet.selectedProperty().addListener((obs, anterior, actual) ->
                habilitarCamposPorTipo());

        // Acción del botón Cancelar
        btnCancelar.setOnAction(e -> cerrarVentana());

        // Estado inicial del formulario
        limpiarCampos();
    }

    public void setDispositivoEditar(Dispositivo dispositivo) {
        if (dispositivo == null) {
            return;
        }

        limpiarCampos();

        this.dispositivoEditar = dispositivo;

        lblTituloFormulario.setText("DISPOSITIVO NORTE — EDITAR DISPOSITIVO");

        // Datos del cliente
        Cliente cliente = dispositivo.getCliente();

        if (cliente != null) {
            txtRutCliente.setText(cliente.getRut());
            txtNombreCliente.setText(cliente.getNombre());
            txtTelefonoCliente.setText(cliente.getTelefono());
        }

        // Datos generales del dispositivo
        txtCodigo.setText(dispositivo.getCodigoInterno());
        txtCodigo.setDisable(true);
        txtMarca.setText(dispositivo.getMarca());
        txtModelo.setText(dispositivo.getModelo());
        txtAlmacenamiento.setText(String.valueOf(dispositivo.getAlmacenamiento()));

        // Datos específicos según el tipo
        if (dispositivo instanceof Notebook) {
            Notebook notebook = (Notebook) dispositivo;

            rbNotebook.setSelected(true);
            txtProcesador.setText(notebook.getTipoProcesador());
            chkPantallaTactil.setSelected(notebook.isPantallaTactil());

        } else if (dispositivo instanceof Tablet) {
            Tablet tablet = (Tablet) dispositivo;

            rbTablet.setSelected(true);
            txtTamanioPantalla.setText(String.valueOf(tablet.getTamanioPantalla()));
            chkTieneLapiz.setSelected(tablet.isTieneLapiz());
        }

        habilitarCamposPorTipo();
    }

    private void habilitarCamposPorTipo() {
        boolean esNotebook = rbNotebook.isSelected();
        boolean esTablet = rbTablet.isSelected();

        // Campos exclusivos de Notebook
        txtProcesador.setDisable(!esNotebook);
        chkPantallaTactil.setDisable(!esNotebook);

        // Campos exclusivos de Tablet
        txtTamanioPantalla.setDisable(!esTablet);
        chkTieneLapiz.setDisable(!esTablet);
    }

    private void cerrarVentana() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void limpiarCampos() {
        dispositivoEditar = null;

        lblTituloFormulario.setText("DISPOSITIVO NORTE — REGISTRO DE DISPOSITIVO");

        // Datos del cliente
        cmbTipoCliente.setValue(null);
        cmbClientesRegistrados.setValue(null);
        txtRutCliente.clear();
        txtNombreCliente.clear();
        txtTelefonoCliente.clear();

        // Datos generales del dispositivo
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtMarca.clear();
        txtModelo.clear();
        txtAlmacenamiento.clear();

        // Selección del tipo
        rbNotebook.setSelected(false);
        rbTablet.setSelected(false);

        // Datos específicos
        txtProcesador.clear();
        chkPantallaTactil.setSelected(false);
        txtTamanioPantalla.clear();
        chkTieneLapiz.setSelected(false);

        // Actualizar habilitación de campos
        habilitarCamposPorTipo();

        lblMensaje.setText("");
    }







}
