package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Dispositivo;

import java.util.List;

public class BdDispositivoDAO implements IDispositivoDAO{

    @Override
    public List<Dispositivo> listarTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public boolean insertar(Dispositivo dispositivo) throws PersistenciaException {
        return false;
    }

    @Override
    public boolean eliminar(String codigoInterno) throws PersistenciaException {
        return false;
    }

    @Override
    public boolean actualizar(Dispositivo dispositivo) throws PersistenciaException {
        return false;
    }

    @Override
    public boolean existeCodigo(String codigoInterno) throws PersistenciaException {
        return false;
    }

    @Override
    public int contarPorCliente(String rutCliente) throws PersistenciaException {
        return 0;
    }

    @Override
    public int contarEnMantencionPorTipo(String tipo) throws PersistenciaException {
        return 0;
    }
}
