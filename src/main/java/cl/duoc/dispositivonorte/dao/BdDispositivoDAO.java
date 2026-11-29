package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.conexionDB.ConexionBD;
import cl.duoc.dispositivonorte.model.Cliente;
import cl.duoc.dispositivonorte.model.Dispositivo;
import cl.duoc.dispositivonorte.model.Notebook;
import cl.duoc.dispositivonorte.model.Tablet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BdDispositivoDAO implements IDispositivoDAO{

    @Override
    public List<Dispositivo> listarTodos() throws SQLException {

        List<Dispositivo> lista = new ArrayList<>();
        String sql = "SELECT d.*, c.nombre, c.telefono " +
                      "FROM dispositivo d INNER JOIN cliente c ON d.cliente = c.rut";

        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                Cliente cliente = new Cliente(
                        rs.getString("cliente"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                );

                String tipo = rs.getString("tipo");

                if (tipo.equalsIgnoreCase("TABLET")){
                    Tablet tablet = new Tablet(
                    rs.getString("codigoInterno"),
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("almacenamiento"),
                    rs.getString("estado"),
                    cliente,
                    rs.getBoolean("tieneLapiz"),
                    rs.getDouble("tamanioPantalla"));
                    lista.add(tablet);
                }
                else if (tipo.equalsIgnoreCase("NOTEBOOK")){
                    Notebook notebook = new Notebook(
                            rs.getString("codigoInterno"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("almacenamiento"),
                            rs.getString("estado"),
                            cliente,
                            rs.getBoolean("pantallaTactil"),
                            rs.getString("tipoProcesador"));
                    lista.add(notebook);
                }
            }
        }
        return lista;
    }

    @Override
    public boolean insertar(Dispositivo dispositivo) throws SQLException {

        String sql = "INSERT INTO dispositivo(codigoInterno,marca,modelo,almacenamiento,estado, " +
                                            "cliente,pantallaTactil,tipoProcesador,tieneLapiz,tamanioPantalla,tipo) " +
                        "VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setString(1, dispositivo.getCodigoInterno());
            ps.setString(2, dispositivo.getMarca());
            ps.setString(3, dispositivo.getModelo());
            ps.setInt(4, dispositivo.getAlmacenamiento());
            ps.setString(5, dispositivo.getEstado());
            ps.setString(6, dispositivo.getCliente().getRut());

            if(dispositivo instanceof Notebook){
                Notebook note = (Notebook) dispositivo;
                ps.setBoolean(7, note.isPantallaTactil());
                ps.setString(8, note.getTipoProcesador());
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.DOUBLE);
                ps.setString(11,"NOTEBOOK");
            }

            else if(dispositivo instanceof Tablet){
                Tablet tablet = (Tablet) dispositivo;
                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.VARCHAR);
                ps.setBoolean(9, tablet.isTieneLapiz());
                ps.setDouble(10, tablet.getTamanioPantalla());
                ps.setString(11, "TABLET");
            }

            return ps.executeUpdate() > 0;

        }


    }

    @Override
    public boolean eliminar(String codigoInterno) throws SQLException {

        String sql = "DELETE FROM dispositivo WHERE codigoInterno = ?";
        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setString(1, codigoInterno);
            return ps.executeUpdate() > 0;

        }

    }

    @Override
    public boolean actualizar(Dispositivo dispositivo) throws SQLException {
        String sql = "UPDATE dispositivo SET marca = ?, modelo = ?, " +
                "almacenamiento = ?, estado = ?, cliente = ?, pantallaTactil = ?, " +
                "tipoProcesador = ?, tieneLapiz = ?, tamanioPantalla = ? WHERE codigoInterno = ? ";

        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setString(1, dispositivo.getMarca());
            ps.setString(2, dispositivo.getModelo());
            ps.setInt(3, dispositivo.getAlmacenamiento());
            ps.setString(4, dispositivo.getEstado());
            ps.setString(5, dispositivo.getCliente().getRut());

            if(dispositivo instanceof Notebook){
                Notebook note = (Notebook) dispositivo;
                ps.setBoolean(6, note.isPantallaTactil());
                ps.setString(7, note.getTipoProcesador());
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.DOUBLE);

            }
            else if(dispositivo instanceof Tablet){
                Tablet tablet = (Tablet) dispositivo;
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.VARCHAR);
                ps.setBoolean(8, tablet.isTieneLapiz());
                ps.setDouble(9, tablet.getTamanioPantalla());

            }
            ps.setString(10, dispositivo.getCodigoInterno());
            return  ps.executeUpdate() > 0;


        }

    }

    @Override
    public boolean existeCodigo(String codigoInterno) throws SQLException {

        String sql = "SELECT codigoInterno FROM dispositivo WHERE codigoInterno = ?";
        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setString(1, codigoInterno);

            try (ResultSet rs = ps.executeQuery()){
                return  rs.next();
            }
        }

    }

    @Override
    public int contarPorCliente(String rutCliente) throws SQLException {

        String sql = "SELECT COUNT(*) FROM dispositivo WHERE cliente = ?";

        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setString(1, rutCliente);
            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    @Override
    public int contarEnMantencionPorTipo(String tipo) throws SQLException {
        String  sql = "SELECT COUNT(*) FROM dispositivo WHERE tipo = ? AND estadp = 'En mantecion'";

        try(
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)){

            ps.setString(1, tipo);
            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return rs.getInt(1);
                }
            }

        }
        return 0;
    }
}
