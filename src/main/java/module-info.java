module cl.duoc.libreria {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.duoc.libreria to javafx.fxml;
    exports cl.duoc.libreria;
}