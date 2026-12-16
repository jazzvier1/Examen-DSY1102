package cl.duoc.libreria.model;

import java.time.LocalDate;

public abstract class Libro implements Regalable {
    private String codigo;
    private String titulo;
    private String autor;
    private LocalDate fechaLanzamiento;
    private int precioBase;
    private EstadoLibro estado;
    private Editorial editorial;

    public Libro(String codigo, String titulo, String autor, LocalDate fechaLanzamiento, int precioBase, Editorial editorial) {
        validarCodigo(codigo);
        this.codigo = codigo;
        setTitulo(titulo);
        setAutor(autor);
        setFechaLanzamiento(fechaLanzamiento);
        setPrecioBase(precioBase);
        setEditorial(editorial);
        estado = EstadoLibro.RECIBIDO;
    }

    public Libro(String codigo, String titulo, String autor, LocalDate fechaLanzamiento, int precioBase, EstadoLibro estado, Editorial editorial) {
        this(codigo, titulo, autor, fechaLanzamiento, precioBase, editorial);
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El titulo no puede estar vacío.");
        }
        this.titulo = titulo.trim();
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor no puede estar vacío.");
        }
        this.autor = autor.trim();
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        if (fechaLanzamiento == null) {
            throw new IllegalArgumentException("Debe elegir una fecha.");
        } else if (fechaLanzamiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha no puede ser futura.");

        }

        this.fechaLanzamiento = fechaLanzamiento;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        if (precioBase > 100000 || precioBase < 1000 ){
            throw new IllegalArgumentException("Precio debe estar entre $1.000 y $100.000 pesos. Sin puntos.");
        }
        this.precioBase = precioBase;
    }

    public EstadoLibro getEstado() {
        return estado;
    }

    public int getPrecioVenta() {
        return calcularPrecioVenta();
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        if (editorial == null) {
            throw new IllegalArgumentException("Debe elegir una editorial.");
        }
        this.editorial = editorial;
    }

    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.length() != 8) {
           throw new IllegalArgumentException("El código debe tener 8 caracteres.");
        }
        if (!codigo.startsWith("lib-")){
            throw new IllegalArgumentException("El código debe empezar con 'lib-'");
        }

        try {
            Integer.parseInt(codigo.substring(4));
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("Después de 'lib-' debe ingresar 4 números.");
        }
    }

    public void avanzarEstado() {
        estado = estado.siguiente();
    }

    public boolean esModificable() {
        return !estado.esUltimo();
    }

    public abstract int calcularPrecioVenta();

    public abstract String getTipo();

}
