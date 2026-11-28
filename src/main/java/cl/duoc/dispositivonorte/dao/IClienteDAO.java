package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Cliente;

import java.util.List;

public interface IClienteDAO {
    List<Cliente> listarTodos() throws PersistenciaException;

    /** Busca un cliente por su RUT */
    Cliente buscarPorRut(String rut) throws PersistenciaException;

    /*Registra un nuevo cliente en la base de datos*/
    boolean insertar(Cliente cliente) throws PersistenciaException;

    /* Actualiza los datos de un cliente existente*/
    boolean actualizar(Cliente cliente) throws PersistenciaException;

    /*Elimina un cliente por su RUT*/
    boolean eliminar(String rut) throws PersistenciaException;

    /* Verifica si ya existe un cliente registrado con el RUT indicado*/
    boolean existeRut(String rut) throws PersistenciaException;
}

