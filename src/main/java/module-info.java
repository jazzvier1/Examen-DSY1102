module cl.duoc.libreria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.libreria to javafx.fxml;
    exports cl.duoc.libreria;

    exports cl.duoc.libreria.controller;
    opens cl.duoc.libreria.controller to javafx.fxml;

    opens cl.duoc.libreria.model to javafx.base;
}