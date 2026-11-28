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
        String sql = "INSERT INTO cliente (rut, nombre, telefono) VALUES (?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Error al insertar al cliente en la base de datos.",e);
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nombre = ?, telefono = ? WHERE rut = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getRut());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Error al actualizar datos del cliente en la base de datos.", e);
        }
    }

    @Override
    public void eliminar(String rut) throws SQLException {

    }

    @Override
    public boolean existeRut(String rut) throws SQLException {
        String sql = "SELECT 1 FROM cliente WHERE rut = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)){
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()){
                return rs.next();
            }
        } catch (SQLException e) {
            throw new SQLException("Error al verificar si existe el RUT del cliente en la base de datos", e);
        }
    }
}