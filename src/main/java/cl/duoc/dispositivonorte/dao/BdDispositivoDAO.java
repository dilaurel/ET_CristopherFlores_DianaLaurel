package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Dispositivo;

import java.sql.SQLException;
import java.util.List;

public class BdDispositivoDAO implements IDispositivoDAO{

    @Override
    public List<Dispositivo> listarTodos() throws SQLException {
        return List.of();
    }

    @Override
    public void insertar(Dispositivo dispositivo) throws SQLException {

    }

    @Override
    public void eliminar(String codigoInterno) throws SQLException {

    }

    @Override
    public void actualizar(Dispositivo dispositivo) throws SQLException {

    }

    @Override
    public boolean existeCodigo(String codigoInterno) throws SQLException {
        return false;
    }

    @Override
    public int contarPorCliente(String rutCliente) throws SQLException {
        return 0;
    }

    @Override
    public int contarEnMantencionPorTipo(String tipo) throws SQLException {
        return 0;
    }
}
