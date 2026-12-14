package cl.duoc.libreria.controller;

import cl.duoc.libreria.model.Editorial;
import cl.duoc.libreria.model.Libro;
import cl.duoc.libreria.repository.LibreriaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class MainController {
    private LibreriaRepository repo;
    private ObservableList<Libro> datos = FXCollections.observableArrayList();
    private FilteredList<Libro> filtrados;
    private ObservableList<Editorial> datosEd = FXCollections.observableArrayList();

    @FXML private TableView<Libro> tblLibros;
    @FXML private TableColumn<Libro, String> colCodigo;
    @FXML private TableColumn<Libro, String> colTitulo;
    @FXML private TableColumn<Libro, String> colAutor;
    @FXML private TableColumn<Libro, String> colTipo;
    @FXML private TableColumn<Libro, String> colPrecio;
    @FXML private TableColumn<Libro, String> colEstado;
    @FXML private TableColumn<Libro, String> colEditorial;
    @FXML private TextField txtBuscar;

    @FXML private TableView<Editorial> tblEditoriales;
    @FXML private TableColumn<Editorial, String> colEdNombre;
    @FXML private TableColumn<Editorial, String> colEdPais;
    @FXML private TableColumn<Editorial, String> colEdTelefono;
    @FXML private TextField txtEdNombre;
    @FXML private TextField txtEdPais;
    @FXML private TextField txtEdTelefono;

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colAutor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAutor()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().calcularPrecioVenta())));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado().toString()));
        colEditorial.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEditorial().getNombre()));

        colEdNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colEdPais.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPais()));
        colEdTelefono.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getTelefono())));

        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> {
            if (filtrados == null) {
                return;
            }
            String texto = nuevo == null ? "" : nuevo.trim().toLowerCase();
            filtrados.setPredicate(l -> texto.isEmpty()
                    || l.getCodigo().toLowerCase().contains(texto)
                    || l.getEditorial().getNombre().toLowerCase().contains(texto));
        });

        tblLibros.setRowFactory(tv -> new TableRow<Libro>() {
            @Override
            protected void updateItem(Libro libro, boolean empty) {
                super.updateItem(libro, empty);
                getStyleClass().removeAll("recibido", "en_venta", "vendido");
                if (!empty && libro != null) {
                    getStyleClass().add(libro.getEstado().name().toLowerCase());
                }
            }
        });
    }

    public void setRepository(LibreriaRepository repo) {
        this.repo = repo;
        datos.setAll(repo.listarLibros());
        filtrados = new FilteredList<>(datos, l -> true);
        tblLibros.setItems(filtrados);
        datosEd.setAll(repo.listarEditoriales());
        tblEditoriales.setItems(datosEd);
    }

    @FXML
    private void onAgregar() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        Libro libro = tblLibros.getSelectionModel().getSelectedItem();
        if (libro == null) {
            mostrarError("Seleccione un libro de la tabla.");
            return;
        }
        if (!libro.esModificable()) {
            mostrarError("No se puede editar un libro vendido.");
            return;
        }
        abrirFormulario(libro);
    }

    @FXML
    private void onEliminar() {
        Libro libro = tblLibros.getSelectionModel().getSelectedItem();
        if (libro == null) {
            mostrarError("Seleccione un libro de la tabla.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Desea eliminar el libro " + libro.getCodigo() + "?", ButtonType.YES, ButtonType.NO);
        confirmacion.setHeaderText(null);
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.YES) {
            try {
                repo.eliminarLibro(libro);
                refrescar();
            } catch (IllegalStateException e) {
                mostrarError(e.getMessage());
            } catch (SQLException e) {
                mostrarError("Error de base de datos: " + e.getMessage());
            }
        }
    }

    @FXML
    private void onAvanzar() {
        Libro libro = tblLibros.getSelectionModel().getSelectedItem();
        if (libro == null) {
            mostrarError("Seleccione un libro de la tabla.");
            return;
        }
        try {
            repo.avanzarEstado(libro);
            refrescar();
        } catch (IllegalStateException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCrearEditorial() {
        try {
            int telefono = Integer.parseInt(txtEdTelefono.getText().trim());
            repo.registrarEditorial(txtEdNombre.getText(), txtEdPais.getText(), telefono);
            datosEd.setAll(repo.listarEditoriales());
            txtEdNombre.clear();
            txtEdPais.clear();
            txtEdTelefono.clear();
        } catch (NumberFormatException e) {
            mostrarError("El teléfono debe ser un número de 9 dígitos.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    private void abrirFormulario(Libro libro) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/libreria/libro-form.fxml"));
            Scene scene = new Scene(loader.load());
            LibroFormController form = loader.getController();
            form.initData(repo, libro);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.initOwner(tblLibros.getScene().getWindow());
            stage.setTitle(libro == null ? "Agregar libro" : "Editar libro");
            stage.setScene(scene);
            stage.showAndWait();
            refrescar();
        } catch (IOException e) {
            mostrarError("No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void refrescar() {
        datos.setAll(repo.listarLibros());
        tblLibros.refresh();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}