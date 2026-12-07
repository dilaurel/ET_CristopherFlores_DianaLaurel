package cl.duoc.dispositivonorte.model;

public class Notebook extends Dispositivo {

    private boolean pantallaTactil;
    private String tipoProcesador;

    public static final String TIPO = "NOTEBOOK";

    public Notebook(boolean pantallaTactil, String tipoProcesador) {
        this.pantallaTactil = pantallaTactil;
        this.tipoProcesador = tipoProcesador;
    }

    public Notebook(String codigoInterno, String marca, String modelo, int almacenamiento, String estado, Cliente cliente, boolean pantallaTactil, String tipoProcesador) {
        super(codigoInterno, marca, modelo, almacenamiento, estado, cliente);

        if(!getCodigoInterno().startsWith("N-"))
            throw new IllegalArgumentException("Para Notebook el código debe comenzar con N- (ej: N-001, N-002).");{}
        setPantallaTactil(pantallaTactil);
        setTipoProcesador(tipoProcesador);
    }

    public boolean isPantallaTactil() {
        return pantallaTactil;
    }

    public void setPantallaTactil(boolean pantallaTactil) {
        this.pantallaTactil = pantallaTactil;
    }

    public String getTipoProcesador() {
        return tipoProcesador;
    }

    public void setTipoProcesador(String tipoProcesador) {

        if(tipoProcesador == null ||
                (!tipoProcesador.equalsIgnoreCase("AMD") &&
                        !tipoProcesador.equalsIgnoreCase("Intel"))) {
            throw new IllegalArgumentException("El procesador del notebook debe ser Intel o AMD.");        }

        this.tipoProcesador = tipoProcesador;
    }



    @Override
    public String getTipo() {
        return "NOTEBOOK";
    }

    @Override
    public int calcularCostoMantencion() {

        int total = 100000;

        if(pantallaTactil){
            total += 30000;
        }

        if(getAlmacenamiento() > 500){
            total += 5000;
        }

        return total;

    }

    @Override
    public int calcularTiempoEntrega() {
        return DIAS_MINIMOS + 2;
    }
}

