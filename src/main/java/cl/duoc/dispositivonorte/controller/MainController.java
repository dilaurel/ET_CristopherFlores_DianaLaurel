package cl.duoc.dispositivonorte.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private TextField txtBuscar;

    @FXML
    private ComboBox<String> cmbFiltroTipo;

    @FXML
    private Button btnNuevo;

    @FXML
    private TableView<?> tblDispositivos;

    @FXML
    private TableColumn<?, ?> colCodigo, colTipo, colMarca, colModelo, colAlmacenamiento, colEstado, colCliente, colCosto, colDias;

    @FXML
    private Button btnEditar, btnAvanzarEstado, btnEliminar;

    @FXML
    private Label lblMensaje;

    @FXML
    public void initialize() {
        btnNuevo.setOnAction(event -> abrirFormulario());
        btnEditar.setOnAction(event -> mostrarInfo("Selecciona un dispositivo para editar."));
        btnAvanzarEstado.setOnAction(event -> mostrarInfo("Selecciona un dispositivo para avanzar estado."));
        btnEliminar.setOnAction(event -> mostrarInfo("Selecciona un dispositivo para eliminar."));

        mostrarInfo("Listo para trabajar.");
    }

    private void abrirFormulario() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/duoc/dispositivonorte/view/formulario-view.fxml")
            );
            Parent root = loader.load();

            Scene scene = new Scene(root);
            java.net.URL css = getClass().getResource("/cl/duoc/dispositivonorte/view/estilos.css");
            if (css != null) {
                scene.getStylesheets().add(css.toExternalForm());
            }

            Stage ventana = new Stage();
            ventana.setTitle("DispositivoNorte — Registro de Dispositivo");
            ventana.setScene(scene);
            ventana.show();
        } catch (IOException e) {
            e.printStackTrace();
            mostrarError("No se pudo abrir el formulario: " + e.getMessage());
        }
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