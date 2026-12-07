package cl.duoc.dispositivonorte.model;

public abstract class Dispositivo implements Entregable {

    private String codigoInterno;
    private String marca;
    private String modelo;
    private int almacenamiento;
    private String estado;
    private Cliente cliente;

    public static final String EST_RECIBIDO = "Recibido";
    public static final String EST_MANTENCION = "En mantencion";
    public static final String EST_LISTO = "Listo";
    public static final String EST_ENTREGADO = "Entregado";

    public Dispositivo() {
    }

    public Dispositivo(String codigoInterno, String marca, String modelo, int almacenamiento, String estado, Cliente cliente) {
        setCodigoInterno(codigoInterno);
        setMarca(marca);
        setModelo(modelo);
        setAlmacenamiento(almacenamiento);
        setEstado(estado);
        setCliente(cliente);

    }

    public String getCodigoInterno() {
        return codigoInterno;
    }

    public void setCodigoInterno(String codInterno) {
        if (codInterno == null || codInterno.isBlank()) {
            throw new IllegalArgumentException("El código interno es obligatorio");
        }

        String codLimpio = codInterno.trim().toUpperCase();
        if (!codLimpio.matches("^[TN]-\\d+$")) {
            throw new IllegalArgumentException("Formato invalido: use T- seguido de numeros (Tablet) o N- seguido de numeros (Notebook).");
        }

        this.codigoInterno = codLimpio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {

        if(marca == null|| marca .isBlank())
            throw new IllegalArgumentException("La marca es obligatoria");

        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {

        if(modelo == null || modelo.isBlank())
            throw new IllegalArgumentException("El modelo es obligatorio");
        this.modelo = modelo.trim();
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {

        if(almacenamiento <32 || almacenamiento >1000)
            throw new IllegalArgumentException("El almacenamiento debe estar entre 32 GB y 1000 GB.");

        this.almacenamiento = almacenamiento;
    }


    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {

        if(estado == null || (!estado.equals(EST_RECIBIDO) && !estado.equals(EST_MANTENCION)
                && !estado.equals(EST_ENTREGADO) && !estado.equals(EST_LISTO) ))

            throw new IllegalArgumentException("Estado invalido. Debe ser: Recibido, En mantencion, Listo o Entregado.");
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {

        if(cliente == null)
            throw new IllegalArgumentException("Se debe asociar a un cliente");

        this.cliente = cliente;
    }

    public abstract String getTipo();

    public void avanzarEstado() {
        switch (this.estado) {
            case EST_RECIBIDO:
                this.estado = EST_MANTENCION;
                break;
            case EST_MANTENCION:
                this.estado = EST_LISTO;
                break;
            case EST_LISTO:
                this.estado = EST_ENTREGADO;
                break;
            default:
                throw new IllegalArgumentException("El dispositivo ya se encuentra en su estado final (Entregado).");
        }
    }
    public abstract int calcularCostoMantencion();
}

