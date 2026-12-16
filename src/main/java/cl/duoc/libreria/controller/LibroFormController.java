package cl.duoc.libreria.controller;

import cl.duoc.libreria.model.Editorial;
import cl.duoc.libreria.model.Infantil;
import cl.duoc.libreria.model.Libro;
import cl.duoc.libreria.model.Novela;
import cl.duoc.libreria.repository.LibreriaRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.time.LocalDate;

public class LibroFormController {
    private LibreriaRepository repo;
    private Libro libroEditar;

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtPrecio;
    @FXML private ComboBox<Editorial> cmbEditorial;
    @FXML private TextField txtPaginas;
    @FXML private CheckBox chkTapaDura;
    @FXML private TextField txtEdad;
    @FXML private CheckBox chkInteractivo;
    @FXML private Button btnCancelar;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Novela", "Infantil"));
        cmbTipo.valueProperty().addListener((obs, anterior, tipo) -> actualizarCampos(tipo));
        actualizarCampos(null);
    }

    public void initData(LibreriaRepository repo, Libro libro) {
        this.repo = repo;
        this.libroEditar = libro;
        cmbEditorial.setItems(FXCollections.observableArrayList(repo.listarEditoriales()));

        if (libro != null) {
            txtCodigo.setText(libro.getCodigo());
            txtCodigo.setDisable(true);
            cmbTipo.setValue(libro.getTipo());
            cmbTipo.setDisable(true);
            txtTitulo.setText(libro.getTitulo());
            txtAutor.setText(libro.getAutor());
            dpFecha.setValue(libro.getFechaLanzamiento());
            txtPrecio.setText(String.valueOf(libro.getPrecioBase()));
            for (Editorial e : repo.listarEditoriales()) {
                if (e.getId() == libro.getEditorial().getId()) {
                    cmbEditorial.setValue(e);
                }
            }
            if (libro instanceof Novela novela) {
                txtPaginas.setText(String.valueOf(novela.getPaginas()));
                chkTapaDura.setSelected(novela.isTapaDura());
            } else if (libro instanceof Infantil infantil) {
                txtEdad.setText(String.valueOf(infantil.getEdadRecomendada()));
                chkInteractivo.setSelected(infantil.isInteractivo());
            }
        }
    }

    private void actualizarCampos(String tipo) {
        boolean novela = "Novela".equals(tipo);
        boolean infantil = "Infantil".equals(tipo);
        txtPaginas.setDisable(!novela);
        chkTapaDura.setDisable(!novela);
        txtEdad.setDisable(!infantil);
        chkInteractivo.setDisable(!infantil);
    }

    @FXML
    private void onGuardar() {
        try {
            Libro nuevo = construirLibro();
            if (libroEditar == null) {
                repo.registrarLibro(nuevo);
            } else {
                aplicarCambios(libroEditar, nuevo);
                repo.editarLibro(libroEditar);
            }
            cerrar();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        } catch (IllegalStateException e) {
            mostrarError(e.getMessage());
        } catch (SQLException e) {
            mostrarError("Error de base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrar();
    }

    private Libro construirLibro() {
        String tipo = cmbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Debe elegir un tipo de libro.");
        }
        String codigo = txtCodigo.getText().trim();
        String titulo = txtTitulo.getText();
        String autor = txtAutor.getText();
        LocalDate fecha = dpFecha.getValue();
        Editorial editorial = cmbEditorial.getValue();

        int precio;
        try {
            precio = Integer.parseInt(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El precio debe ser un número entero, sin puntos.");
        }

        if (tipo.equals("Novela")) {
            int paginas;
            try {
                paginas = Integer.parseInt(txtPaginas.getText().trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Las páginas deben ser un número entero.");
            }
            return new Novela(codigo, titulo, autor, paginas, chkTapaDura.isSelected(), fecha, precio, editorial);
        }

        int edad;
        try {
            edad = Integer.parseInt(txtEdad.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La edad debe ser un número entero.");
        }
        return new Infantil(codigo, titulo, autor, edad, chkInteractivo.isSelected(), fecha, precio, editorial);
    }

    private void aplicarCambios(Libro destino, Libro origen) {
        destino.setTitulo(origen.getTitulo());
        destino.setAutor(origen.getAutor());
        destino.setFechaLanzamiento(origen.getFechaLanzamiento());
        destino.setPrecioBase(origen.getPrecioBase());
        destino.setEditorial(origen.getEditorial());
        if (destino instanceof Novela dn) {
            Novela on = (Novela) origen;
            dn.setPaginas(on.getPaginas());
            dn.setTapaDura(on.isTapaDura());
        } else if (destino instanceof Infantil di) {
            Infantil oi = (Infantil) origen;
            di.setEdadRecomendada(oi.getEdadRecomendada());
            di.setInteractivo(oi.isInteractivo());
        }
    }

    private void cerrar() {
        ((Stage) btnCancelar.getScene().getWindow()).close();
    }

    private void mostrarError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}