package cl.duoc.libreria.model;

public enum EstadoLibro {
    RECIBIDO("Recibido"),
    EN_VENTA("En venta"),
    VENDIDO("Vendido");

    private final String texto;

    EstadoLibro(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString(){
        return texto;
    }

    public boolean esUltimo(){
        return (this.ordinal() == values().length - 1);
    }

    public EstadoLibro siguiente() {
        if (esUltimo()) {
            throw new IllegalStateException("El libro ya esta vendido y no puede cambiar de estado.");
        }
        return values()[this.ordinal() + 1];
    }
}