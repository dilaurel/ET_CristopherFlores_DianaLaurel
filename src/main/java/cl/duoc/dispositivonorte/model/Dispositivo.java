package cl.duoc.dispositivonorte.model;

public abstract class Dispositivo implements Entregable {

    private String codigoInterno;
    private String marca;
    private String modelo;
    private int almacenamiento;
    private String estado;
    private Cliente cliente;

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

    public void setCodigoInterno(String codigoInterno) {
        this.codigoInterno = codigoInterno;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAlmacenamiento() {
        return almacenamiento;
    }

    public void setAlmacenamiento(int almacenamiento) {
        this.almacenamiento = almacenamiento;
    }


    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public abstract String getTipo();

    public void avanzarEstado() {
        switch (this.estado) {
            case "Recibido":
                this.estado = "En mantención";
                break;
            case "En mantención":
                this.estado = "Listo";
                break;
            case "Listo":
                this.estado = "Entregado";
                break;
            default:
                break;
        }


    }
    public abstract int calcularCostoMantencion();
}
