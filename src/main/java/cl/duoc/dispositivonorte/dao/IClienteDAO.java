
package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.conexionDB.PersistenciaException;
import cl.duoc.dispositivonorte.model.Cliente;

import java.util.List;

public interface IClienteDAO {

    List<Cliente> listarTodos() throws PersistenciaException;

    void insertar(Cliente cliente) throws PersistenciaException;

    void actualizar(Cliente cliente) throws PersistenciaException;

    boolean existeRut(String rut) throws PersistenciaException;
}



