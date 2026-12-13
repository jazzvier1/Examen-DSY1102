package cl.duoc.libreria.model;

public class Editorial {
    private int id;
    private String nombre;
    private String pais;
    private int telefono;

    public Editorial(int id, String nombre, String pais, int telefono) {
        this(nombre, pais, telefono);
        this.id = id;
    }

    public Editorial(String nombre, String pais, int telefono) {
        setNombre(nombre);
        setPais(pais);
        setTelefono(telefono);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        if (pais == null || pais.isBlank()) {
            throw new IllegalArgumentException("El País no puede estar vacío.");
        }
        this.pais = pais.trim();
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        if (telefono > 999999999 || telefono < 100000000) {
            throw new IllegalArgumentException("El numero de telefono debe tener 9 digitos.");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
