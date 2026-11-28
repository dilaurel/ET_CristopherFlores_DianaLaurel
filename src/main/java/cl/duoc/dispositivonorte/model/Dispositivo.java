package cl.duoc.dispositivonorte.model;

public abstract class Dispositivo {

    public void avanzarEstado() {}
    public abstract int calcularCostoMantencion();
    public abstract int calcularTiempoEntrega();
}
