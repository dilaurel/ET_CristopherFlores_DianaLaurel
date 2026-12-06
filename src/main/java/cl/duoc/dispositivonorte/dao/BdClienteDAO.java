
package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.conexionDB.ConexionBD;
import cl.duoc.dispositivonorte.conexionDB.PersistenciaException;
import cl.duoc.dispositivonorte.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BdClienteDAO implements IClienteDAO {

    @Override
    public List<Cliente> listarTodos() throws PersistenciaException {

        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT id, rut, nombre, telefono " +
                "FROM cliente ORDER BY id";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                );

                clientes.add(cliente);
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al listar los clientes.", e);
        }

        return clientes;
    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {

        String sql = "INSERT INTO cliente (rut, nombre, telefono) " +
                "VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al insertar un cliente.", e);
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {

        String sql = "UPDATE cliente SET rut = ?, nombre = ?, telefono = ? " +
                "WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al actualizar un cliente.", e);
        }
    }

    @Override
    public boolean existeRut(String rut) throws PersistenciaException {

        String sql = "SELECT 1 FROM cliente WHERE rut = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rut);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al buscar un cliente.", e);
        }
    }
}


