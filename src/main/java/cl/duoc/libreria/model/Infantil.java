package cl.duoc.libreria.model;

import java.time.LocalDate;

public class Infantil extends Libro{
    private int edadRecomendada;
    private boolean isInteractivo;

    public Infantil(String codigo, String titulo, String autor, int edadRecomendada, boolean isInteractivo, LocalDate fechaLanzamiento, int precioBase, Editorial editorial) {
        super(codigo, titulo, autor, fechaLanzamiento, precioBase, editorial);
        setEdadRecomendada(edadRecomendada);
        setInteractivo(isInteractivo);
    }

    public Infantil(String codigo, String titulo, String autor, int edadRecomendada, boolean isInteractivo, LocalDate fechaLanzamiento, int precioBase, EstadoLibro estado, Editorial editorial) {
        super(codigo, titulo, autor, fechaLanzamiento, precioBase, estado, editorial);
        setEdadRecomendada(edadRecomendada);
        setInteractivo(isInteractivo);
    }

    public int getEdadRecomendada() {
        return edadRecomendada;
    }

    public void setEdadRecomendada(int edadRecomendada) {
        if (edadRecomendada > 12 || edadRecomendada < 0) {
            throw new IllegalArgumentException("Edad recomendada debe estar entre 0 y 12.");
        }
        this.edadRecomendada = edadRecomendada;
    }

    public boolean isInteractivo() {
        return isInteractivo;
    }

    public void setInteractivo(boolean interactivo) {
        isInteractivo = interactivo;
    }

    @Override
    public int calcularPrecioVenta() {
        int precioVenta = getPrecioBase();
        if(isInteractivo){
            precioVenta = precioVenta + 3000;
        }
        if (edadRecomendada <= 3) {
            precioVenta = (int) (precioVenta * 0.9);
        }
        return  precioVenta;
    }

    @Override
    public String getTipo() {
        return "Infantil";
    }

    @Override
    public int calcularCostoEnvoltorio() {
        return 1000;
    }
}
