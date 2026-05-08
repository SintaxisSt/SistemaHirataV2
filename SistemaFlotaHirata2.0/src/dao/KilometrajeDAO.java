// dao/KilometrajeDAO.java
package dao;

import config.DatabaseConfig;
import model.Kilometraje;
import java.sql.*;
import java.util.*;

public class KilometrajeDAO {

    public void agregar(Kilometraje kilometraje) throws Exception {
        String sql = "INSERT INTO kilometraje (camion_id, km_agregados, km_total, fecha_registro) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, kilometraje.getCamionId());
            ps.setInt(2, kilometraje.getKmAgregados());
            ps.setInt(3, kilometraje.getKmTotal());
            ps.setTimestamp(4, java.sql.Timestamp.valueOf(kilometraje.getFechaRegistro()));
            ps.executeUpdate();
        }
    }

    public List<Kilometraje> listarTodos() throws Exception {
        List<Kilometraje> lista = new ArrayList<>();
        String sql = "SELECT * FROM kilometraje ORDER BY fecha_registro DESC";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Kilometraje k = new Kilometraje();
                k.setId(rs.getInt("id"));
                k.setCamionId(rs.getInt("camion_id"));
                k.setKmAgregados(rs.getInt("km_agregados"));
                k.setKmTotal(rs.getInt("km_total"));
                k.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
                lista.add(k);
            }
        }
        return lista;
    }

    public List<Kilometraje> listarPorCamion(int camionId) throws Exception {
        List<Kilometraje> lista = new ArrayList<>();
        String sql = "SELECT * FROM kilometraje WHERE camion_id = ? ORDER BY fecha_registro DESC";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, camionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Kilometraje k = new Kilometraje();
                k.setId(rs.getInt("id"));
                k.setCamionId(rs.getInt("camion_id"));
                k.setKmAgregados(rs.getInt("km_agregados"));
                k.setKmTotal(rs.getInt("km_total"));
                k.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
                lista.add(k);
            }
        }
        return lista;
    }

    public Kilometraje obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM kilometraje WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Kilometraje k = new Kilometraje();
                k.setId(rs.getInt("id"));
                k.setCamionId(rs.getInt("camion_id"));
                k.setKmAgregados(rs.getInt("km_agregados"));
                k.setKmTotal(rs.getInt("km_total"));
                k.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
                return k;
            }
        }
        return null;
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM kilometraje WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerKmTotalPorCamion(int camionId) throws Exception {
        String sql = "SELECT SUM(km_agregados) as total FROM kilometraje WHERE camion_id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, camionId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }
}