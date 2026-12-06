package cl.duoc.dispositivonorte.controller;

import cl.duoc.dispositivonorte.conexionDB.PersistenciaException;
import cl.duoc.dispositivonorte.dao.BdDispositivoDAO;
import cl.duoc.dispositivonorte.dao.IDispositivoDAO;
import cl.duoc.dispositivonorte.model.Dispositivo;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class MainController {

    // Controles de búsqueda y filtro
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroTipo;
    @FXML private Label lblTotalRegistros;

    // Tabla y sus 9 columnas
    @FXML private TableView<Dispositivo> tblDispositivos;
    @FXML private TableColumn<Dispositivo, String> colCodigo;
    @FXML private TableColumn<Dispositivo, String> colTipo;
    @FXML private TableColumn<Dispositivo, String> colMarca;
    @FXML private TableColumn<Dispositivo, String> colModelo;
    @FXML private TableColumn<Dispositivo, Integer> colAlmacenamiento;
    @FXML private TableColumn<Dispositivo, String> colCliente;
    @FXML private TableColumn<Dispositivo, String> colEstado;
    @FXML private TableColumn<Dispositivo, Integer> colCosto;
    @FXML private TableColumn<Dispositivo, Integer> colDias;

    // Botones de acción y mensajes
    @FXML private Button btnNuevo;
    @FXML private Button btnEditar;
    @FXML private Button btnAvanzarEstado;
    @FXML private Button btnEliminar;
    @FXML private Label lblMensaje;

    private final IDispositivoDAO dispositivoDAO = new BdDispositivoDAO();
    private final ObservableList<Dispositivo> listaMaestra = FXCollections.observableArrayList();
    private FilteredList<Dispositivo> listaFiltrada;

    @FXML
    public void initialize() {
        configurarColumnas();
        configurarFiltros();
        configurarBotones();
        cargarDatosDesdeBD();
    }

    // 1. Mapeo de las 9 columnas de la tabla (RF2, C2, C3)
    private void configurarColumnas() {
        colCodigo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCodigoInterno()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTipo()));
        colMarca.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getMarca()));
        colModelo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getModelo()));
        colAlmacenamiento.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getAlmacenamiento()).asObject());

        // Cliente asociado (RUT + Nombre)
        colCliente.setCellValueFactory(cell -> {
            if (cell.getValue().getCliente() != null) {
                return new SimpleStringProperty(
                        cell.getValue().getCliente().getRut() + " - " + cell.getValue().getCliente().getNombre()
                );
            }
            return new SimpleStringProperty("Sin cliente");
        });

        colEstado.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEstado()));
        colCosto.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().calcularCostoMantencion()).asObject());
        colDias.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().calcularTiempoEntrega()).asObject());
    }

    // 2. Búsqueda en tiempo real (RF3) + Filtro por tipo combinado (I3)
    private void configurarFiltros() {
        cmbFiltroTipo.setItems(FXCollections.observableArrayList("Todos", "Notebook", "Tablet"));
        cmbFiltroTipo.getSelectionModel().selectFirst();

        listaFiltrada = new FilteredList<>(listaMaestra, d -> true);
        tblDispositivos.setItems(listaFiltrada);

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cmbFiltroTipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
    }

    private void aplicarFiltros() {
        String textoBusqueda = (txtBuscar.getText() == null) ? "" : txtBuscar.getText().trim().toLowerCase();
        String tipoSeleccionado = cmbFiltroTipo.getValue();

        listaFiltrada.setPredicate(dispositivo -> {
            // Criterio I3: Filtro por tipo
            boolean coincideTipo = (tipoSeleccionado == null || tipoSeleccionado.equals("Todos"))
                    || dispositivo.getTipo().equalsIgnoreCase(tipoSeleccionado);

            // Criterio RF3: Búsqueda por código interno o por cliente (RUT o Nombre)
            boolean coincideTexto = textoBusqueda.isEmpty();
            if (!coincideTexto) {
                boolean matchCodigo = dispositivo.getCodigoInterno() != null
                        && dispositivo.getCodigoInterno().toLowerCase().contains(textoBusqueda);

                boolean matchCliente = false;
                if (dispositivo.getCliente() != null) {
                    String rut = dispositivo.getCliente().getRut() != null ? dispositivo.getCliente().getRut().toLowerCase() : "";
                    String nombre = dispositivo.getCliente().getNombre() != null ? dispositivo.getCliente().getNombre().toLowerCase() : "";
                    matchCliente = rut.contains(textoBusqueda) || nombre.contains(textoBusqueda);
                }
                coincideTexto = matchCodigo || matchCliente;
            }

            return coincideTipo && coincideTexto;
        });

        actualizarContador();
    }

    private void actualizarContador() {
        lblTotalRegistros.setText("Dispositivos registrados: " + listaFiltrada.size());
    }

    // 3. Eventos y validaciones de botones (RF1, RF4, RF5, C6)
    private void configurarBotones() {
        // RF1: Abrir formulario para nuevo registro
        btnNuevo.setOnAction(e -> abrirFormulario(null));

        // RF4: Validar selección y abrir formulario en modo edición
        btnEditar.setOnAction(e -> {
            Dispositivo seleccionado = obtenerSeleccionado("editar");
            if (seleccionado != null) {
                abrirFormulario(seleccionado);
            }
        });

        // C6: Validar selección y avanzar estado secuencialmente
        btnAvanzarEstado.setOnAction(e -> {
            Dispositivo seleccionado = obtenerSeleccionado("avanzar su estado");
            if (seleccionado == null) return;

            try {
                seleccionado.avanzarEstado(); // Lanza IllegalArgumentException si ya está en "Entregado"
                dispositivoDAO.actualizar(seleccionado);
                tblDispositivos.refresh();
                mostrarMensaje("Estado de " + seleccionado.getCodigoInterno() + " actualizado a: " + seleccionado.getEstado(), false);
            } catch (IllegalArgumentException ex) {
                mostrarMensaje(ex.getMessage(), true);
            } catch (PersistenciaException ex) {
                mostrarMensaje("Error al actualizar estado en base de datos: " + ex.getMessage(), true);
            }
        });

        // RF5: Validar selección, pedir confirmación y eliminar
        btnEliminar.setOnAction(e -> {
            Dispositivo seleccionado = obtenerSeleccionado("eliminar");
            if (seleccionado == null) return;

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar eliminación");
            confirmacion.setHeaderText("¿Eliminar dispositivo " + seleccionado.getCodigoInterno() + "?");
            confirmacion.setContentText("Esta acción eliminará el registro permanentemente de la base de datos.");

            Optional<ButtonType> resultado = confirmacion.showAndWait();
            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
                try {
                    dispositivoDAO.eliminar(seleccionado.getCodigoInterno());
                    cargarDatosDesdeBD();
                    mostrarMensaje("Dispositivo " + seleccionado.getCodigoInterno() + " eliminado correctamente.", false);
                } catch (PersistenciaException ex) {
                    mostrarMensaje("Error al eliminar en base de datos: " + ex.getMessage(), true);
                }
            }
        });
    }

    // Validación común de fila seleccionada en la tabla
    private Dispositivo obtenerSeleccionado(String accion) {
        Dispositivo seleccionado = tblDispositivos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un dispositivo de la tabla para " + accion + ".", true);
            return null;
        }
        return seleccionado;
    }

    // Carga / recarga desde MySQL (RF8)
    public void cargarDatosDesdeBD() {
        try {
            listaMaestra.setAll(dispositivoDAO.listarTodos());
            aplicarFiltros();
            lblMensaje.setText("");
        } catch (PersistenciaException ex) {
            mostrarMensaje("Error al cargar dispositivos desde la base de datos: " + ex.getMessage(), true);
        }
    }

    // Apertura modal de la vista secundaria (RF1, RF4)
    private void abrirFormulario(Dispositivo dispositivo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/dispositivonorte/view/formulario-view.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.setDispositivoEditar(dispositivo);

            Stage stage = new Stage();
            stage.setTitle(dispositivo == null ? "Nuevo Dispositivo" : "Editar Dispositivo — " + dispositivo.getCodigoInterno());
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            // Al cerrar el modal, recargamos la tabla desde BD para reflejar altas o ediciones
            cargarDatosDesdeBD();
        } catch (IOException ex) {
            mostrarMensaje("No se pudo abrir el formulario: " + ex.getMessage(), true);
            ex.printStackTrace();
        }
    }

    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(esError
                ? "-fx-text-fill: #B91C1C; -fx-font-weight: bold;"
                : "-fx-text-fill: #15803D; -fx-font-weight: bold;");
    }
}


