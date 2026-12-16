package cl.duoc.libreria;

import cl.duoc.libreria.controller.MainController;
import cl.duoc.libreria.dao.EditorialDAOImpl;
import cl.duoc.libreria.dao.LibroDAOImpl;
import cl.duoc.libreria.repository.LibreriaRepository;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class LibreriaApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LibreriaApp.class.getResource("libreria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 500);
        MainController controller = fxmlLoader.getController();
        try {
            LibreriaRepository repo = new LibreriaRepository(new LibroDAOImpl(), new EditorialDAOImpl());
            controller.setRepository(repo);
        } catch (SQLException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudo conectar a la base de datos: " + e.getMessage()).showAndWait();
            Platform.exit();
            return;
        }
        stage.setTitle("Gestion de Libreria");
        stage.setScene(scene);
        stage.show();
    }
}