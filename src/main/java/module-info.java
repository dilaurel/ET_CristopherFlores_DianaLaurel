module cl.duoc.dispositivonorte {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.dispositivonorte to javafx.fxml;
    opens cl.duoc.dispositivonorte.controller to javafx.fxml;
    opens cl.duoc.dispositivonorte.model to javafx.base;

    exports cl.duoc.dispositivonorte;
    exports cl.duoc.dispositivonorte.controller;
    exports cl.duoc.dispositivonorte.model;
}