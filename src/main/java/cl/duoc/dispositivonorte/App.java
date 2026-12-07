package cl.duoc.dispositivonorte;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {
    private static final String RUTA_VISTAS = "/cl/duoc/dispositivonorte/view/";
    private static final String VISTA_PRINCIPAL = RUTA_VISTAS + "main-view.fxml";
    private static final String ESTILOS = RUTA_VISTAS + "estilos.css";

    private static Stage stagePrincipal;

    @Override
    public void start(Stage stage) throws IOException {
        stagePrincipal = stage;
        Scene scene = crearEscena("main-view.fxml");
        stage.setTitle("Taller de Mantenciones DispositivoNorte");
        stage.setScene(scene);
        stage.show();
    }

    public static Scene crearEscena(String nombreFxml) throws IOException {
        String rutaCompleta = RUTA_VISTAS + nombreFxml;
        URL vista = App.class.getResource(rutaCompleta);
        if (vista == null) {
            throw new IllegalStateException("No se encontró la vista: " + rutaCompleta);
        }

        Parent root = FXMLLoader.load(vista);
        Scene scene = new Scene(root);

        URL css = App.class.getResource(ESTILOS);
        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        } else {
            System.err.println("No se encontró el archivo de estilos: " + ESTILOS);
        }

        return scene;
    }

    public static <T> T cambiarVista(String nombreFxml, String titulo) throws IOException {
        String rutaCompleta = RUTA_VISTAS + nombreFxml;
        URL vista = App.class.getResource(rutaCompleta);
        if (vista == null) {
            throw new IllegalStateException("No se encontró la vista: " + rutaCompleta);
        }

        FXMLLoader loader = new FXMLLoader(vista);
        Parent root = loader.load();
        Scene scene = new Scene(root);

        URL css = App.class.getResource(ESTILOS);
        if (css != null) {
            scene.getStylesheets().add(css.toExternalForm());
        }

        stagePrincipal.setTitle(titulo);
        stagePrincipal.setScene(scene);
        stagePrincipal.show();
        return loader.getController();
    }
}