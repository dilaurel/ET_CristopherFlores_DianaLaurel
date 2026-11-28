package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Dispositivo;

public class BdDispositivoDAO implements IDispositivoDAO{
    @Override
    public boolean insertar(Dispositivo d) {
        return false;
    }

    @Override
    public boolean existeCodigo(String cod) {
        return false;
    }

    @Override
    public int contarActivosPorCliente(String rut) {
        return 0;
    }
}
