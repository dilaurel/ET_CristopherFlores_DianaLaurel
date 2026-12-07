package cl.duoc.dispositivonorte.dao;

import cl.duoc.dispositivonorte.conexionDB.ConexionBD;
import cl.duoc.dispositivonorte.conexionDB.PersistenciaException;
import cl.duoc.dispositivonorte.model.Cliente;
import cl.duoc.dispositivonorte.model.Dispositivo;
import cl.duoc.dispositivonorte.model.Notebook;
import cl.duoc.dispositivonorte.model.Tablet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BdDispositivoDAO implements IDispositivoDAO{


    @Override
    public List<Dispositivo> listarTodos() throws PersistenciaException {

        List<Dispositivo> lista = new ArrayList<>();

        String sql = "SELECT d.*, c.id AS cliente_id, " +
                "c.rut AS cliente_rut, " +
                "c.nombre AS cliente_nombre, " +
                "c.telefono AS cliente_telefono " +
                "FROM dispositivo d " +
                "INNER JOIN cliente c ON d.cliente = c.rut " +
                "ORDER BY d.codigoInterno";

        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Cliente cliente = new Cliente(

                        rs.getString("cliente_rut"),
                        rs.getString("cliente_nombre"),
                        rs.getString("cliente_telefono")
                );

                if (Tablet.TIPO.equalsIgnoreCase(rs.getString("tipo"))) {
                    Tablet tablet = new Tablet(
                            rs.getString("codigoInterno"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("almacenamiento"),
                            rs.getString("estado"),
                            cliente,
                            rs.getBoolean("tieneLapiz"),
                            rs.getDouble("tamanioPantalla")
                    );

                    lista.add(tablet);

                } else {

                    Notebook notebook = new Notebook(
                            rs.getString("codigoInterno"),
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("almacenamiento"),
                            rs.getString("estado"),
                            cliente,
                            rs.getBoolean("pantallaTactil"),
                            rs.getString("tipoProcesador")
                    );

                    lista.add(notebook);
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al listar los dispositivos.", e);
        }

        return lista;
    }



    @Override
    public void insertar(Dispositivo dispositivo) throws PersistenciaException {

        String sql = "INSERT INTO dispositivo(codigoInterno,marca,modelo,almacenamiento,estado, " +
                "cliente,pantallaTactil,tipoProcesador,tieneLapiz,tamanioPantalla,tipo) " +
                "VALUES(?,?,?,?,?,?,?,?,?,?,?)";

        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, dispositivo.getCodigoInterno());
            ps.setString(2, dispositivo.getMarca());
            ps.setString(3, dispositivo.getModelo());
            ps.setInt(4, dispositivo.getAlmacenamiento());
            ps.setString(5, dispositivo.getEstado());
            ps.setString(6, dispositivo.getCliente().getRut());

            if (dispositivo instanceof Notebook) {

                Notebook note = (Notebook) dispositivo;

                ps.setBoolean(7, note.isPantallaTactil());
                ps.setString(8, note.getTipoProcesador());
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.DOUBLE);
                ps.setString(11, "NOTEBOOK");

            } else if (dispositivo instanceof Tablet) {

                Tablet tablet = (Tablet) dispositivo;

                ps.setNull(7, Types.BOOLEAN);
                ps.setNull(8, Types.VARCHAR);
                ps.setBoolean(9, tablet.isTieneLapiz());
                ps.setDouble(10, tablet.getTamanioPantalla());
                ps.setString(11, "TABLET");

            } else {
                throw new PersistenciaException(
                        "Tipo de dispositivo no reconocido."
                );
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al guardar dispositivo.", e
            );
        }
    }



    @Override
    public void eliminar(String codigoInterno) throws PersistenciaException {

        String sql = "DELETE FROM dispositivo WHERE codigoInterno = ?";

        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, codigoInterno);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al eliminar dispositivo.", e
            );
        }
    }



    @Override
    public void actualizar(Dispositivo dispositivo) throws PersistenciaException {

        String sql = "UPDATE dispositivo SET marca = ?, modelo = ?, " +
                "almacenamiento = ?, estado = ?, cliente = ?, " +
                "pantallaTactil = ?, tipoProcesador = ?, " +
                "tieneLapiz = ?, tamanioPantalla = ? " +
                "WHERE codigoInterno = ?";

        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, dispositivo.getMarca());
            ps.setString(2, dispositivo.getModelo());
            ps.setInt(3, dispositivo.getAlmacenamiento());
            ps.setString(4, dispositivo.getEstado());
            ps.setString(5, dispositivo.getCliente().getRut());

            if (dispositivo instanceof Notebook) {

                Notebook note = (Notebook) dispositivo;

                ps.setBoolean(6, note.isPantallaTactil());
                ps.setString(7, note.getTipoProcesador());
                ps.setNull(8, Types.BOOLEAN);
                ps.setNull(9, Types.DOUBLE);

            } else if (dispositivo instanceof Tablet) {

                Tablet tablet = (Tablet) dispositivo;

                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.VARCHAR);
                ps.setBoolean(8, tablet.isTieneLapiz());
                ps.setDouble(9, tablet.getTamanioPantalla());

            } else {
                throw new PersistenciaException(
                        "Tipo de dispositivo no reconocido."
                );
            }

            ps.setString(10, dispositivo.getCodigoInterno());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al actualizar dispositivo.", e
            );
        }
    }


    @Override
    public boolean existeCodigo(String codigoInterno) throws PersistenciaException {

        String sql = "SELECT codigoInterno FROM dispositivo WHERE codigoInterno = ?";

        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, codigoInterno);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al comprobar si existe el código del dispositivo.", e
            );
        }
    }


    @Override
    public int contarPorCliente(String rut) throws PersistenciaException {
        String sql = "SELECT COUNT(*) FROM dispositivo WHERE UPPER(TRIM(cliente)) = UPPER(TRIM(?)) AND estado <> ?";

        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)
        ) {
            ps.setString(1, rut);
            ps.setString(2, Dispositivo.EST_ENTREGADO);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al contar dispositivos activos del cliente.", e);
        }

        return 0;
    }



    @Override
    public int contarEnMantencionPorTipo(String tipo) throws PersistenciaException {

        String sql = "SELECT COUNT(*) FROM dispositivo WHERE tipo = ? AND estado <> ?";
        try (
                Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement ps = conexion.prepareStatement(sql)
        ) {

            ps.setString(1, tipo);
            ps.setString(2, Dispositivo.EST_ENTREGADO);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al contar dispositivos en mantención.", e
            );
        }

        return 0;
    }

}

