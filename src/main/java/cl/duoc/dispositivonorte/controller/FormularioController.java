package cl.duoc.dispositivonorte.controller;

import cl.duoc.dispositivonorte.conexionDB.PersistenciaException;
import cl.duoc.dispositivonorte.dao.BdClienteDAO;
import cl.duoc.dispositivonorte.dao.BdDispositivoDAO;
import cl.duoc.dispositivonorte.dao.IClienteDAO;
import cl.duoc.dispositivonorte.dao.IDispositivoDAO;
import cl.duoc.dispositivonorte.model.Cliente;
import cl.duoc.dispositivonorte.model.Dispositivo;
import cl.duoc.dispositivonorte.model.Notebook;
import cl.duoc.dispositivonorte.model.Tablet;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.List;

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

    private final IClienteDAO clienteDAO = new BdClienteDAO();
    private final IDispositivoDAO dispositivoDAO = new BdDispositivoDAO();
    private Dispositivo dispositivoEditar;

    @FXML
    public void initialize() {
        ToggleGroup grupoTipo = new ToggleGroup();
        rbNotebook.setToggleGroup(grupoTipo);
        rbTablet.setToggleGroup(grupoTipo);

        rbNotebook.selectedProperty().addListener((obs, anterior, actual) -> habilitarCamposPorTipo());
        rbTablet.selectedProperty().addListener((obs, anterior, actual) -> habilitarCamposPorTipo());

        // Configurar selector de modo cliente y carga desde BD
        cmbTipoCliente.setItems(FXCollections.observableArrayList("Cliente Nuevo", "Cliente Registrado"));
        cmbTipoCliente.valueProperty().addListener((obs, ant, act) -> actualizarModoCliente());

        cmbClientesRegistrados.valueProperty().addListener((obs, ant, seleccionado) -> {
            if (seleccionado != null) {
                txtRutCliente.setText(seleccionado.getRut());
                txtNombreCliente.setText(seleccionado.getNombre());
                txtTelefonoCliente.setText(seleccionado.getTelefono());
            }
        });

        btnCancelar.setOnAction(e -> cerrarVentana());
        btnGuardar.setOnAction(e -> guardarDispositivo());

        cargarClientesRegistrados();
        limpiarCampos();
    }

    private void cargarClientesRegistrados() {
        try {
            List<Cliente> clientes = clienteDAO.listarTodos();
            cmbClientesRegistrados.setItems(FXCollections.observableArrayList(clientes));
        } catch (PersistenciaException e) {
            mostrarMensaje("Error al cargar clientes registrados: " + e.getMessage(), true);
        }
    }

    private void actualizarModoCliente() {
        boolean esRegistrado = "Cliente Registrado".equals(cmbTipoCliente.getValue());

        cmbClientesRegistrados.setDisable(!esRegistrado);
        txtRutCliente.setDisable(esRegistrado);
        txtNombreCliente.setDisable(esRegistrado);
        txtTelefonoCliente.setDisable(esRegistrado);

        if (!esRegistrado) {
            cmbClientesRegistrados.setValue(null);
            txtRutCliente.clear();
            txtNombreCliente.clear();
            txtTelefonoCliente.clear();
        }
    }

    public void setDispositivoEditar(Dispositivo dispositivo) {
        if (dispositivo == null) {
            return;
        }

        limpiarCampos();
        this.dispositivoEditar = dispositivo;
        lblTituloFormulario.setText("DISPOSITIVO NORTE — EDITAR DISPOSITIVO");

        Cliente cliente = dispositivo.getCliente();
        if (cliente != null) {
            cmbTipoCliente.setValue("Cliente Registrado");
            for (Cliente c : cmbClientesRegistrados.getItems()) {
                if (c.getRut().equalsIgnoreCase(cliente.getRut())) {
                    cmbClientesRegistrados.setValue(c);
                    break;
                }
            }
            txtRutCliente.setText(cliente.getRut());
            txtNombreCliente.setText(cliente.getNombre());
            txtTelefonoCliente.setText(cliente.getTelefono());
        }

        txtCodigo.setText(dispositivo.getCodigoInterno());
        txtCodigo.setDisable(true);
        txtMarca.setText(dispositivo.getMarca());
        txtModelo.setText(dispositivo.getModelo());
        txtAlmacenamiento.setText(String.valueOf(dispositivo.getAlmacenamiento()));

        // El tipo no cambia al editar
        rbNotebook.setDisable(true);
        rbTablet.setDisable(true);

        if (dispositivo instanceof Notebook) {
            Notebook note = (Notebook) dispositivo;
            rbNotebook.setSelected(true);
            txtProcesador.setText(note.getTipoProcesador());
            chkPantallaTactil.setSelected(note.isPantallaTactil());
        } else if (dispositivo instanceof Tablet) {
            Tablet tablet = (Tablet) dispositivo;
            rbTablet.setSelected(true);
            txtTamanioPantalla.setText(String.valueOf(tablet.getTamanioPantalla()));
            chkTieneLapiz.setSelected(tablet.isTieneLapiz());
        }

        habilitarCamposPorTipo();
    }

    private void guardarDispositivo() {
        try {
            // 1. Validar datos básicos de entrada
            String codigo = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim().toUpperCase();
            String marca = txtMarca.getText() == null ? "" : txtMarca.getText().trim();
            String modelo = txtModelo.getText() == null ? "" : txtModelo.getText().trim();
            String almTexto = txtAlmacenamiento.getText() == null ? "" : txtAlmacenamiento.getText().trim();

            if (almTexto.isEmpty()) {
                mostrarMensaje("Debe ingresar el almacenamiento en GB (entre 32 y 1000).", true);
                return;
            }

            int almacenamiento;
            try {
                almacenamiento = Integer.parseInt(almTexto);
            } catch (NumberFormatException e) {
                mostrarMensaje("El almacenamiento debe ser un número entero válido.", true);
                return;
            }

            if (!rbNotebook.isSelected() && !rbTablet.isSelected()) {
                mostrarMensaje("Debe seleccionar si el dispositivo es Notebook o Tablet.", true);
                return;
            }

            // 2. Validar datos del cliente en memoria SIN guardarlo aún en MySQL
            Cliente clientePrevalidado = prevalidarClienteSinGuardar();
            if (clientePrevalidado == null) return;

            String estado = (dispositivoEditar != null)
                    ? dispositivoEditar.getEstado()
                    : Dispositivo.EST_RECIBIDO;

            // 3. Validar todos los campos del dispositivo (código, marca, modelo, procesador/pantalla)
            Dispositivo dispositivoGuardar;
            if (rbNotebook.isSelected()) {
                dispositivoGuardar = new Notebook(
                        codigo, marca, modelo, almacenamiento, estado,
                        clientePrevalidado, chkPantallaTactil.isSelected(), txtProcesador.getText()
                );
            } else {
                String tamTexto = txtTamanioPantalla.getText() == null ? "" : txtTamanioPantalla.getText().trim();
                if (tamTexto.isEmpty()) {
                    mostrarMensaje("Debe ingresar el tamaño de pantalla (entre 8.0 y 12.0 pulgadas).", true);
                    return;
                }
                double tamanioPantalla;
                try {
                    tamanioPantalla = Double.parseDouble(tamTexto);
                } catch (NumberFormatException e) {
                    mostrarMensaje("El tamaño de pantalla debe ser un número decimal válido (ej: 10.5).", true);
                    return;
                }

                dispositivoGuardar = new Tablet(
                        codigo, marca, modelo, almacenamiento, estado,
                        clientePrevalidado, chkTieneLapiz.isSelected(), tamanioPantalla
                );
            }

            // 4. Validar reglas de negocio en BD (C5, R2, R3) antes de insertar nada
            if (dispositivoEditar == null) {
                if (dispositivoDAO.existeCodigo(codigo)) {
                    mostrarMensaje("Ya existe un dispositivo registrado con el código " + codigo + ".", true);
                    return;
                }

                int cantidadActual = dispositivoDAO.contarPorCliente(clientePrevalidado.getRut());
                if (cantidadActual >= 3) {
                    mostrarMensaje("El cliente " + clientePrevalidado.getNombre() + " ya tiene " + cantidadActual + " dispositivos registrados (máximo 3).", true);
                    return;
                }

                String tipoConstante = rbNotebook.isSelected() ? Notebook.TIPO : Tablet.TIPO;
                int limiteTipo = rbNotebook.isSelected() ? 5 : 10;
                if (dispositivoDAO.contarEnMantencionPorTipo(tipoConstante) >= limiteTipo) {
                    mostrarMensaje("Se alcanzó la capacidad máxima de " + limiteTipo + " dispositivos activos para " + tipoConstante + ".", true);
                    return;
                }
            }



            // 5. Todo es válido: recién ahora se inserta el cliente (si es nuevo) y el dispositivo
            Cliente clienteFinal = persistirClienteSiEsNuevo(clientePrevalidado);
            dispositivoGuardar.setCliente(clienteFinal);

            if (dispositivoEditar == null) {
                dispositivoDAO.insertar(dispositivoGuardar);
            } else {
                dispositivoDAO.actualizar(dispositivoGuardar);
            }

            cerrarVentana();

        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (PersistenciaException e) {
            mostrarMensaje("Error de persistencia: " + e.getMessage(), true);
        }
    }


    private Cliente prevalidarClienteSinGuardar() throws PersistenciaException {
        String modo = cmbTipoCliente.getValue();
        if (modo == null) {
            mostrarMensaje("Seleccione si usará un Cliente Nuevo o Cliente Registrado.", true);
            return null;
        }

        if ("Cliente Registrado".equals(modo)) {
            Cliente seleccionado = cmbClientesRegistrados.getValue();
            if (seleccionado == null) {
                mostrarMensaje("Debe seleccionar un cliente registrado de la lista.", true);
                return null;
            }
            return seleccionado;
        } else {
            Cliente nuevo = new Cliente(
                    txtRutCliente.getText(),
                    txtNombreCliente.getText(),
                    txtTelefonoCliente.getText()
            );

            if (clienteDAO.existeRut(nuevo.getRut())) {
                mostrarMensaje("El RUT " + nuevo.getRut() + " ya existe. Selecciónelo en 'Cliente Registrado'.", true);
                return null;
            }
            return nuevo;
        }
    }

    private Cliente resolverCliente() throws PersistenciaException {
        String modo = cmbTipoCliente.getValue();
        if (modo == null) {
            mostrarMensaje("Seleccione si usará un Cliente Nuevo o Cliente Registrado.", true);
            return null;
        }

        if ("Cliente Registrado".equals(modo)) {
            Cliente seleccionado = cmbClientesRegistrados.getValue();
            if (seleccionado == null) {
                mostrarMensaje("Debe seleccionar un cliente registrado de la lista.", true);
                return null;
            }
            return seleccionado;
        } else {
            // Valida formato de RUT, nombre y teléfono mediante el constructor sin ID
            Cliente nuevo = new Cliente(
                    txtRutCliente.getText(),
                    txtNombreCliente.getText(),
                    txtTelefonoCliente.getText()
            );

            if (clienteDAO.existeRut(nuevo.getRut())) {
                mostrarMensaje("El RUT " + nuevo.getRut() + " ya existe. Selecciónelo en 'Cliente Registrado'.", true);
                return null;
            }

            clienteDAO.insertar(nuevo);

            // Recuperar el registro recién creado con su ID autoincremental asignado por MySQL
            return clienteDAO.listarTodos().stream()
                    .filter(c -> c.getRut().equalsIgnoreCase(nuevo.getRut()))
                    .findFirst()
                    .orElse(nuevo);
        }
    }

    private Cliente persistirClienteSiEsNuevo(Cliente cliente) throws PersistenciaException {
        if ("Cliente Nuevo".equals(cmbTipoCliente.getValue())) {
            clienteDAO.insertar(cliente);
            return clienteDAO.listarTodos().stream()
                    .filter(c -> c.getRut().equalsIgnoreCase(cliente.getRut()))
                    .findFirst()
                    .orElse(cliente);
        }
        return cliente;
    }

    private void habilitarCamposPorTipo() {
        boolean esNotebook = rbNotebook.isSelected();
        boolean esTablet = rbTablet.isSelected();

        txtProcesador.setDisable(!esNotebook);
        chkPantallaTactil.setDisable(!esNotebook);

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

        cmbTipoCliente.setValue("Cliente Nuevo");
        cmbClientesRegistrados.setValue(null);
        txtRutCliente.clear();
        txtNombreCliente.clear();
        txtTelefonoCliente.clear();
        actualizarModoCliente();

        txtCodigo.clear();
        txtCodigo.setDisable(false);
        txtMarca.clear();
        txtModelo.clear();
        txtAlmacenamiento.clear();

        rbNotebook.setDisable(false);
        rbTablet.setDisable(false);
        rbNotebook.setSelected(false);
        rbTablet.setSelected(false);

        txtProcesador.clear();
        chkPantallaTactil.setSelected(false);
        txtTamanioPantalla.clear();
        chkTieneLapiz.setSelected(false);

        habilitarCamposPorTipo();
        lblMensaje.setText("");
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError
                ? "-fx-text-fill: #B91C1C; -fx-font-weight: bold;"
                : "-fx-text-fill: #15803D; -fx-font-weight: bold;");
    }
}