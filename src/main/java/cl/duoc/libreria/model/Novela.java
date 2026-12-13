package cl.duoc.libreria.model;

import java.time.LocalDate;

public class Novela extends Libro {
    private int paginas;
    private boolean isTapaDura;

    public Novela(String codigo, String titulo, String autor, int paginas, boolean isTapaDura, LocalDate fechaLanzamiento, int precioBase, Editorial editorial) {
        super(codigo, titulo, autor, fechaLanzamiento, precioBase, editorial);
        setPaginas(paginas);
        setTapaDura(isTapaDura);
    }

    public Novela(String codigo, String titulo, String autor, int paginas, boolean isTapaDura, LocalDate fechaLanzamiento, int precioBase, EstadoLibro estado, Editorial editorial) {
        super(codigo, titulo, autor, fechaLanzamiento, precioBase, estado, editorial);
        setPaginas(paginas);
        setTapaDura(isTapaDura);
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas > 1500 || paginas < 50) {
            throw new IllegalArgumentException("Número de páginas debe ser entre 50 y 1.500.");
        }
        this.paginas = paginas;
    }

    public boolean isTapaDura() {
        return isTapaDura;
    }

    public void setTapaDura(boolean tapaDura) {
        isTapaDura = tapaDura;
    }

    @Override
    public int calcularPrecioVenta() {
        int precioVenta = getPrecioBase();
        if (isTapaDura) {
            precioVenta = precioVenta + 2000;
        }
        if (paginas > 500){
            precioVenta = precioVenta + 1500;
        }
        return precioVenta;
    }

    @Override
    public String getTipo() {
        return "Novela";
    }

    @Override
    public int calcularCostoEnvoltorio() {
        return 1500;
    }
}
