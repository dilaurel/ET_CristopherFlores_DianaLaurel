package cl.duoc.dispositivonorte.conexionDB;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args) {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            System.out.println("Conectado a dispositivonorte: " + (conn != null && !conn.isClosed()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

