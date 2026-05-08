// dao/PiezaDAO.java
package dao;

import config.DatabaseConfig;
import model.Pieza;
import java.sql.*;
import java.util.*;

public class PiezaDAO {

    public void agregar(Pieza pieza) throws Exception {
        String sql = "INSERT INTO piezas (nombre, cantidad, ubicacion) VALUES (?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pieza.getNombre());
            ps.setInt(2, pieza.getCantidad());
            ps.setString(3, pieza.getUbicacion());
            ps.executeUpdate();
        }
    }

    public List<Pieza> listarTodos() throws Exception {
        List<Pieza> lista = new ArrayList<>();
        String sql = "SELECT * FROM piezas";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Pieza p = new Pieza();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setUbicacion(rs.getString("ubicacion"));
                lista.add(p);
            }
        }
        return lista;
    }

    public Pieza obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM piezas WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Pieza p = new Pieza();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setUbicacion(rs.getString("ubicacion"));
                return p;
            }
        }
        return null;
    }

    public void actualizar(Pieza pieza) throws Exception {
        String sql = "UPDATE piezas SET nombre=?, cantidad=?, ubicacion=? WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pieza.getNombre());
            ps.setInt(2, pieza.getCantidad());
            ps.setString(3, pieza.getUbicacion());
            ps.setInt(4, pieza.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM piezas WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerCantidadPiezas() throws Exception {
        String sql = "SELECT COUNT(*) as total FROM piezas";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }
}