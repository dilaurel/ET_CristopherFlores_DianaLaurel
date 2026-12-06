package cl.duoc.dispositivonorte.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

public class FormularioController {

    private static final String ESTILO_ERROR = "-fx-border-color: #d32f2f; -fx-border-width: 2;";
    private static final String ESTADO_INICIAL = "Recibido";

    @FXML
    private Label lblTituloFormulario;

    @FXML
    private ComboBox<String> cmbTipoCliente;

    @FXML
    private ComboBox<String> cmbClientesRegistrados;

    @FXML
    private TextField txtRutCliente;

    @FXML
    private TextField txtNombreCliente;

    @FXML
    private TextField txtTelefonoCliente;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtAlmacenamiento;

    @FXML
    private RadioButton rbNotebook;

    @FXML
    private RadioButton rbTablet;

    @FXML
    private TextField txtProcesador;

    @FXML
    private CheckBox chkPantallaTactil;

    @FXML
    private TextField txtTamanioPantalla;

    @FXML
    private CheckBox chkTieneLapiz;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnCancelar;

    @FXML
    private Label lblMensaje;

    private final ToggleGroup grupoTipo = new ToggleGroup();

    @FXML
    public void initialize() {
        rbNotebook.setToggleGroup(grupoTipo);
        rbTablet.setToggleGroup(grupoTipo);

        cmbTipoCliente.setItems(FXCollections.observableArrayList("Cliente existente", "Cliente nuevo"));

        grupoTipo.selectedToggleProperty().addListener((obs, anterior, actual) -> habilitarSegunTipo());
        cmbTipoCliente.valueProperty().addListener((obs, anterior, actual) -> habilitarCamposCliente());

        btnGuardar.setOnAction(event -> guardarDispositivo());
        btnCancelar.setOnAction(event -> cerrarVentana());

        habilitarSegunTipo();
        habilitarCamposCliente();
        mostrarInfo("Ingrese los datos del nuevo dispositivo. Se registrará en estado \"Recibido\".");
    }

    private void habilitarSegunTipo() {
        boolean esNotebook = rbNotebook.isSelected();
        boolean esTablet = rbTablet.isSelected();

        txtProcesador.setDisable(!esNotebook);
        chkPantallaTactil.setDisable(!esNotebook);
        if (!esNotebook) {
            txtProcesador.clear();
            chkPantallaTactil.setSelected(false);
        }

        txtTamanioPantalla.setDisable(!esTablet);
        chkTieneLapiz.setDisable(!esTablet);
        if (!esTablet) {
            txtTamanioPantalla.clear();
            chkTieneLapiz.setSelected(false);
        }
    }

    private void habilitarCamposCliente() {
        String tipoCliente = cmbTipoCliente.getValue();
        boolean sinSeleccion = tipoCliente == null || tipoCliente.isBlank();
        boolean esExistente = "Cliente existente".equals(tipoCliente);
        boolean esNuevo = "Cliente nuevo".equals(tipoCliente);

        cmbClientesRegistrados.setDisable(!esExistente);

        // Deshabilitados si no ha elegido tipo o si eligió "Cliente existente"
        txtRutCliente.setDisable(sinSeleccion || esExistente);
        txtNombreCliente.setDisable(sinSeleccion || esExistente);
        txtTelefonoCliente.setDisable(sinSeleccion || esExistente);

        if (esExistente) {
        } else if (esNuevo) {
            cmbClientesRegistrados.getSelectionModel().clearSelection();
            txtRutCliente.clear();
            txtNombreCliente.clear();
            txtTelefonoCliente.clear();
        } else {
            cmbClientesRegistrados.getSelectionModel().clearSelection();
            txtRutCliente.clear();
            txtNombreCliente.clear();
            txtTelefonoCliente.clear();
        }
    }


    private void guardarDispositivo() {
        if (!validarFormulario()) {
            return;
        }

        String codigo = txtCodigo.getText().trim();
        String marca = txtMarca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String almacenamiento = txtAlmacenamiento.getText().trim();
        String estado = ESTADO_INICIAL;

        String tipoDispositivo = rbNotebook.isSelected() ? "Notebook" : "Tablet";
        String procesador = txtProcesador.getText().trim();
        boolean pantallaTactil = chkPantallaTactil.isSelected();
        String tamanioPantalla = txtTamanioPantalla.getText().trim();
        boolean tieneLapiz = chkTieneLapiz.isSelected();

        String rutCliente = txtRutCliente.getText().trim();
        String nombreCliente = txtNombreCliente.getText().trim();
        String telefonoCliente = txtTelefonoCliente.getText().trim();

        mostrarExito("Dispositivo validado (" + tipoDispositivo + ", estado: " + estado + "). Falta conectar DAO.");
    }

    private boolean validarFormulario() {
        limpiarErrores();

        if (txtCodigo.getText() == null || txtCodigo.getText().isBlank()) {
            return error(txtCodigo, "Código: es un campo obligatorio.");
        }
        if (txtMarca.getText() == null || txtMarca.getText().isBlank()) {
            return error(txtMarca, "Marca: es un campo obligatorio.");
        }
        if (txtModelo.getText() == null || txtModelo.getText().isBlank()) {
            return error(txtModelo, "Modelo: es un campo obligatorio.");
        }
        if (txtAlmacenamiento.getText() == null || txtAlmacenamiento.getText().isBlank()) {
            return error(txtAlmacenamiento, "Almacenamiento: es un campo obligatorio.");
        }
        if (!rbNotebook.isSelected() && !rbTablet.isSelected()) {
            return error(rbNotebook, "Tipo: seleccione Notebook o Tablet.");
        }
        if (rbNotebook.isSelected() && (txtProcesador.getText() == null || txtProcesador.getText().isBlank())) {
            return error(txtProcesador, "Procesador: es obligatorio para Notebook.");
        }
        if (rbTablet.isSelected() && (txtTamanioPantalla.getText() == null || txtTamanioPantalla.getText().isBlank())) {
            return error(txtTamanioPantalla, "Tamaño de pantalla: es obligatorio para Tablet.");
        }

        String tipoCliente = cmbTipoCliente.getValue();
        if (tipoCliente == null || tipoCliente.isBlank()) {
            return error(cmbTipoCliente, "Cliente: seleccione Cliente existente o Cliente nuevo.");
        }

        if ("Cliente existente".equals(tipoCliente)) {
            if (cmbClientesRegistrados.getValue() == null || cmbClientesRegistrados.getValue().isBlank()) {
                return error(cmbClientesRegistrados, "Cliente: seleccione un cliente registrado.");
            }
        } else {
            if (txtRutCliente.getText() == null || txtRutCliente.getText().isBlank()) {
                return error(txtRutCliente, "RUT del cliente: es un campo obligatorio.");
            }
            if (txtNombreCliente.getText() == null || txtNombreCliente.getText().isBlank()) {
                return error(txtNombreCliente, "Nombre del cliente: es un campo obligatorio.");
            }
        }

        return true;
    }
    private boolean error(Control campo, String mensaje) {
        campo.setStyle(ESTILO_ERROR);
        mostrarError(mensaje);
        campo.requestFocus();
        return false;
    }

    private void limpiarErrores() {
        for (Control campo : new Control[]{
                txtCodigo, txtMarca, txtModelo, rbNotebook,
                txtProcesador, txtTamanioPantalla, txtRutCliente, txtNombreCliente
        }) {
            campo.setStyle("");
        }
    }

    private void cerrarVentana() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void mostrarExito(String mensaje) {
        lblMensaje.setStyle("-fx-text-fill: #1e4620; -fx-background-color: #eef5ec; -fx-padding: 6 10;");
        lblMensaje.setText(mensaje);
    }

    private void mostrarInfo(String mensaje) {
        lblMensaje.setStyle("-fx-text-fill: #1f3a56; -fx-background-color: #eef3f8; -fx-padding: 6 10;");
        lblMensaje.setText(mensaje);
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setStyle("-fx-text-fill: #8a1f1f; -fx-background-color: #fbeeee; -fx-padding: 6 10;");
        lblMensaje.setText(mensaje);
    }
}