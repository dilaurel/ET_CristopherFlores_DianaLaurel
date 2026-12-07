package cl.duoc.dispositivonorte.model;

public class Tablet extends Dispositivo {

    private boolean tieneLapiz;
    private double tamanioPantalla;

    public static final String TIPO = "TABLET";

    public Tablet(boolean tieneLapiz, double tamanioPantalla) {
        this.setTieneLapiz(tieneLapiz);
        this.setTamanioPantalla(tamanioPantalla);
    }

    public Tablet(String codigoInterno, String marca, String modelo, int almacenamiento, String estado, Cliente cliente, boolean tieneLapiz, double tamanioPantalla) {
        super(codigoInterno, marca, modelo, almacenamiento, estado, cliente);
        if (!getCodigoInterno().startsWith("T-"))
            throw new IllegalArgumentException("Para Tablet el código debe comenzar con T- (ej: T-001, T-0020).");
        setTieneLapiz(tieneLapiz);
        setTamanioPantalla(tamanioPantalla);
    }

    public boolean isTieneLapiz() {
        return tieneLapiz;
    }

    public void setTieneLapiz(boolean tieneLapiz) {
        this.tieneLapiz = tieneLapiz;
    }

    public double getTamanioPantalla() {
        return tamanioPantalla;
    }

    public void setTamanioPantalla(double tamanioPantalla) {

        if(tamanioPantalla < 8.0 ||  tamanioPantalla > 12.0)
            throw new IllegalArgumentException("El tamano de pantalla de la Tablet debe ser entre 8 y 12 pulgadas.");

        this.tamanioPantalla = tamanioPantalla;
    }



    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public int calcularCostoMantencion() {
        int total = 50000;

        if(tieneLapiz){
            total += 10000;
        }

        if(tamanioPantalla >=8 && tamanioPantalla <=10){
            total += 5000;
        } else if (tamanioPantalla >10 && tamanioPantalla <=12) {
            total += 12000;
        }


        return total;
    }

    @Override
    public int calcularTiempoEntrega() {
        return DIAS_MINIMOS + 1;
    }
}
