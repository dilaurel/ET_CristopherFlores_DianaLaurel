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
        String sql = "SELECT id, rut, nombre, telefono FROM cliente ORDER BY id";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setRut(rs.getString("rut"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setTelefono(rs.getString("telefono"));
                clientes.add(cliente);
            }
        }
        return clientes;
    }

    @Override
    public boolean insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (rut, nombre, telefono) VALUES (?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET rut = ?, nombre = ?, telefono = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setInt(4, cliente.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean existeRut(String rut) throws SQLException {
        if (rut == null || rut.isBlank()) {
            return false;
        }

        String sql = "SELECT 1 FROM cliente WHERE rut = ? LIMIT 1";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rut.trim().toUpperCase());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}