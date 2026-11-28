module cl.duoc.dispositivonorte {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.dispositivonorte to javafx.fxml;
    opens cl.duoc.dispositivonorte.controller to javafx.fxml;
    exports cl.duoc.dispositivonorte;
}