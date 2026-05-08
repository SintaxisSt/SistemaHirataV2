// dao/SoftwareDAO.java
package dao;

import config.DatabaseConfig;
import model.Software;
import java.sql.*;
import java.util.*;

public class SoftwareDAO {

    public void agregar(Software software) throws Exception {
        String sql = "INSERT INTO software (equipo_id, nombre, version, fecha_instalacion) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, software.getEquipoId());
            ps.setString(2, software.getNombre());
            ps.setString(3, software.getVersion());
            ps.setDate(4, java.sql.Date.valueOf(software.getFechaInstalacion()));
            ps.executeUpdate();
        }
    }

    public List<Software> listarTodos() throws Exception {
        List<Software> lista = new ArrayList<>();
        String sql = "SELECT * FROM software";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Software s = new Software();
                s.setId(rs.getInt("id"));
                s.setEquipoId(rs.getInt("equipo_id"));
                s.setNombre(rs.getString("nombre"));
                s.setVersion(rs.getString("version"));
                s.setFechaInstalacion(rs.getDate("fecha_instalacion").toLocalDate());
                lista.add(s);
            }
        }
        return lista;
    }

    public List<Software> listarPorEquipo(int equipoId) throws Exception {
        List<Software> lista = new ArrayList<>();
        String sql = "SELECT * FROM software WHERE equipo_id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, equipoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Software s = new Software();
                s.setId(rs.getInt("id"));
                s.setEquipoId(rs.getInt("equipo_id"));
                s.setNombre(rs.getString("nombre"));
                s.setVersion(rs.getString("version"));
                s.setFechaInstalacion(rs.getDate("fecha_instalacion").toLocalDate());
                lista.add(s);
            }
        }
        return lista;
    }

    public Software obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM software WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Software s = new Software();
                s.setId(rs.getInt("id"));
                s.setEquipoId(rs.getInt("equipo_id"));
                s.setNombre(rs.getString("nombre"));
                s.setVersion(rs.getString("version"));
                s.setFechaInstalacion(rs.getDate("fecha_instalacion").toLocalDate());
                return s;
            }
        }
        return null;
    }

    public void actualizar(Software software) throws Exception {
        String sql = "UPDATE software SET equipo_id=?, nombre=?, version=?, fecha_instalacion=? WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, software.getEquipoId());
            ps.setString(2, software.getNombre());
            ps.setString(3, software.getVersion());
            ps.setDate(4, java.sql.Date.valueOf(software.getFechaInstalacion()));
            ps.setInt(5, software.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM software WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerCantidadSoftware() throws Exception {
        String sql = "SELECT COUNT(*) as total FROM software";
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