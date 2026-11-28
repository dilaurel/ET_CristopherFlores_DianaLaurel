package cl.duoc.dispositivonorte.dao;
import cl.duoc.dispositivonorte.model.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface IClienteDAO {
    List<Cliente> listarTodos() throws SQLException;

    /* Busca un cliente por su RUT */
    Cliente buscarPorRut(String rut) throws SQLException;

    /*Registra un nuevo cliente en la base de datos*/
    boolean insertar(Cliente cliente) throws SQLException;

    /* Actualiza los datos de un cliente existente*/
    boolean actualizar(Cliente cliente) throws SQLException;

    /*Elimina un cliente por su RUT*/
    boolean eliminar(String rut) throws SQLException;

    /* Verifica si ya existe un cliente registrado con el RUT indicado*/
    boolean existeRut(String rut) throws SQLException;
}

