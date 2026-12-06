package cl.duoc.dispositivonorte.model;

public class Cliente {
    private int id;
    private String rut;
    private String nombre;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String rut, String nombre, String telefono) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank())
            throw new IllegalArgumentException("El RUT del cliente es obligatorio.");

        String rutLimpio = rut.trim().toUpperCase();
        if (!rutLimpio.matches("^[0-9]{7,8}-[0-9K]$"))
            throw new IllegalArgumentException("Formato invalido: use 7 u 8 numeros, guion y digito verificador (ej: 12345678-9).");
        this.rut = rutLimpio;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank())
            throw new IllegalArgumentException("El teléfono del cliente es obligatorio.");
        String telLimpio = telefono.trim();
        if (!telLimpio.matches("^(\\+56)?[0-9]{9}$"))
            throw new IllegalArgumentException("Formato invalido: ingrese 9 digitos (ej: 912345678 o +56912345678).");
        this.telefono = telLimpio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
