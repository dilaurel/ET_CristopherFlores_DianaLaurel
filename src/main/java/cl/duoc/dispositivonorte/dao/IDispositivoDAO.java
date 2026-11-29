package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.model.Dispositivo;

import java.sql.SQLException;
import java.util.List;

public interface IDispositivoDAO {

    List<Dispositivo> listarTodos() throws SQLException;

    /* Guarda un dispositivo nuevo con todos sus datos*/
    boolean insertar(Dispositivo dispositivo) throws SQLException;

    /* Elimina el dispositivo con el código interno indicado*/
    boolean eliminar(String codigoInterno) throws SQLException;

    /*Modifica datos del dispositivo*/
    boolean actualizar(Dispositivo dispositivo) throws SQLException;

    /*Verifica si ya existe un dispositivo con el código interno indicado*/
    boolean existeCodigo(String codigoInterno) throws SQLException;

    /*Cuenta cuántos dispositivos están asociados a un cliente por su RUT*/
    int contarPorCliente(String rutCliente) throws SQLException;

    /* Cuenta cuántos dispositivos existen En Mantencion para cada tipo y validar el cupo máimo*/
    int contarEnMantencionPorTipo(String tipo) throws SQLException;
}

