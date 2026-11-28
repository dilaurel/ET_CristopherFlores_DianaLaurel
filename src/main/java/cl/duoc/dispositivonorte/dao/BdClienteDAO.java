package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Cliente;

import java.util.List;

public class BdClienteDAO implements IClienteDAO {
    @Override
    public List<Cliente> listarTodos() throws SQLException {
        return List.of();
    }

    @Override
    public Cliente buscarPorRut(String rut) throws SQLException {
        return null;
    }

    @Override
    public void insertar(Cliente cliente) throws SQLException {

    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {

    }

    @Override
    public void eliminar(String rut) throws SQLException {

    }

    @Override
    public boolean existeRut(String rut) throws SQLException {
        return false;
    }
}
