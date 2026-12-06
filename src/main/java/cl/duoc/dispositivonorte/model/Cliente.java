package cl.duoc.dispositivonorte.model;

public class Cliente {

    private int id;
    private String rut;
    private String nombre;
    private String telefono;


    public Cliente(String rut, String nombre, String telefono) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        this.id = id;

    }

    public String getRut() {
        return rut;
    }

    public void setRut(String r) {
        if (r == null || r.isBlank())
            throw new IllegalArgumentException("El RUT del cliente es obligatorio.");

        if (!r.trim().matches("^\\d{7,8}-[\\dkK]$"))
            throw new IllegalArgumentException("RUT invalido. Use formato 12345678-9.");

        this.rut = r.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String n) {

        if (n == null || n.isBlank())
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");

        this.nombre = n.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String t) {

        if (t == null || !t.trim().matches("^\\d{9}$"))
            throw new IllegalArgumentException("El telefono debe tener exactamente 9 digitos numericos (ej: 912345678).");

        this.telefono = t.trim();
    }

    @Override
    public String toString() {
        return rut + " - " + nombre;
    }
}
