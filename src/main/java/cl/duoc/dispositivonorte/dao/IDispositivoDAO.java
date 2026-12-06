
package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.conexionDB.PersistenciaException;
import cl.duoc.dispositivonorte.model.Dispositivo;

import java.util.List;

public interface IDispositivoDAO {

    List<Dispositivo> listarTodos() throws PersistenciaException;

    void insertar(Dispositivo dispositivo) throws PersistenciaException;

    void eliminar(String codigoInterno) throws PersistenciaException;

    void actualizar(Dispositivo dispositivo) throws PersistenciaException;

    boolean existeCodigo(String codigoInterno) throws PersistenciaException;

    int contarPorCliente(int idCliente) throws PersistenciaException;

    int contarEnMantencionPorTipo(String tipo) throws PersistenciaException;
}

