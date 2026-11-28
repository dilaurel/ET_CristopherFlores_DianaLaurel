package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Dispositivo;

import java.util.List;

public interface IDispositivoDAO {

    List<Dispositivo> listarTodos() throws PersistenciaException;

    /* Guarda un dispositivo nuevo con todos sus datos*/
    boolean insertar(Dispositivo dispositivo) throws PersistenciaException;;

    /* Elimina el dispositivo con el código interno indicado*/
    boolean eliminar(String codigoInterno) throws PersistenciaException;

    /*Modifica datos del dispositivo*/
    boolean actualizar(Dispositivo dispositivo) throws PersistenciaException;

    /*Verifica si ya existe un dispositivo con el código interno indicado*/
    boolean existeCodigo(String codigoInterno) throws PersistenciaException;

    /*Cuenta cuántos dispositivos están asociados a un cliente por su RUT*/
    int contarPorCliente(String rutCliente) throws PersistenciaException;

    /* Cuenta cuántos dispositivos existen En Mantencion para cada tipo y validar el cupo máimo*/
    int contarEnMantencionPorTipo(String tipo) throws PersistenciaException;
}

