package cl.duoc.dispositivonorte.dao;
import cl.duoc.dispositivonorte.conexionDB.ConexionBD;
import cl.duoc.dispositivonorte.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BdClienteDAO implements IClienteDAO {
    @Override
    public List<Cliente> listarTodos() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT rut, nombre, telefono FROM cliente ORDER BY rut";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                );
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            throw new SQLException("Error al obtener lista clientes desde la base de datos.", e);
        }
        return clientes;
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
