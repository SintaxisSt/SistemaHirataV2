// dao/MantenimientoDAO.java
package dao;

import config.DatabaseConfig;
import model.Mantenimiento;
import java.sql.*;
import java.util.*;

public class MantenimientoDAO {

    public void agregar(Mantenimiento mantenimiento) throws Exception {
        String sql = "INSERT INTO mantenimiento (camion_id, tipo, descripcion, fecha) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, mantenimiento.getCamionId());
            ps.setString(2, mantenimiento.getTipo());
            ps.setString(3, mantenimiento.getDescripcion());
            ps.setDate(4, java.sql.Date.valueOf(mantenimiento.getFecha()));
            ps.executeUpdate();
        }
    }

    public List<Mantenimiento> listarTodos() throws Exception {
        List<Mantenimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimiento ORDER BY fecha DESC";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Mantenimiento m = new Mantenimiento();
                m.setId(rs.getInt("id"));
                m.setCamionId(rs.getInt("camion_id"));
                m.setTipo(rs.getString("tipo"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                lista.add(m);
            }
        }
        return lista;
    }

    public List<Mantenimiento> listarPorCamion(int camionId) throws Exception {
        List<Mantenimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimiento WHERE camion_id = ? ORDER BY fecha DESC";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, camionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Mantenimiento m = new Mantenimiento();
                m.setId(rs.getInt("id"));
                m.setCamionId(rs.getInt("camion_id"));
                m.setTipo(rs.getString("tipo"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                lista.add(m);
            }
        }
        return lista;
    }

    public Mantenimiento obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM mantenimiento WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Mantenimiento m = new Mantenimiento();
                m.setId(rs.getInt("id"));
                m.setCamionId(rs.getInt("camion_id"));
                m.setTipo(rs.getString("tipo"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                return m;
            }
        }
        return null;
    }

    public void actualizar(Mantenimiento mantenimiento) throws Exception {
        String sql = "UPDATE mantenimiento SET camion_id=?, tipo=?, descripcion=?, fecha=? WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, mantenimiento.getCamionId());
            ps.setString(2, mantenimiento.getTipo());
            ps.setString(3, mantenimiento.getDescripcion());
            ps.setDate(4, java.sql.Date.valueOf(mantenimiento.getFecha()));
            ps.setInt(5, mantenimiento.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM mantenimiento WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerCantidadMantenimientos() throws Exception {
        String sql = "SELECT COUNT(*) as total FROM mantenimiento";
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