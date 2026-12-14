package cl.duoc.libreria.controller;

import cl.duoc.libreria.model.Libro;
import cl.duoc.libreria.repository.LibreriaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class MainController {
    private LibreriaRepository repo;
    private ObservableList<Libro> datos = FXCollections.observableArrayList();
    private FilteredList<Libro> filtrados;

    @FXML private TableView<Libro> tblLibros;
    @FXML private TableColumn<Libro, String> colCodigo;
    @FXML private TableColumn<Libro, String> colTitulo;
    @FXML private TableColumn<Libro, String> colAutor;
    @FXML private TableColumn<Libro, String> colTipo;
    @FXML private TableColumn<Libro, String> colPrecio;
    @FXML private TableColumn<Libro, String> colEstado;
    @FXML private TableColumn<Libro, String> colEditorial;
    @FXML private TextField txtBuscar;

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colAutor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAutor()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().calcularPrecioVenta())));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado().toString()));
        colEditorial.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEditorial().getNombre()));
    }

    public void setRepository(LibreriaRepository repo) {
        this.repo = repo;
        datos.setAll(repo.listarLibros());
        filtrados = new FilteredList<>(datos, l -> true);
        tblLibros.setItems(filtrados);
    }
}