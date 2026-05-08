// dao/MantenimientoEquipoDAO.java
package dao;

import config.DatabaseConfig;
import model.MantenimientoEquipo;
import java.sql.*;
import java.util.*;

public class MantenimientoEquipoDAO {

    public void agregar(MantenimientoEquipo mantenimiento) throws Exception {
        String sql = "INSERT INTO mantenimiento_equipos (equipo_id, tipo, descripcion, fecha, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, mantenimiento.getEquipoId());
            ps.setString(2, mantenimiento.getTipo());
            ps.setString(3, mantenimiento.getDescripcion());
            ps.setDate(4, java.sql.Date.valueOf(mantenimiento.getFecha()));
            ps.setString(5, mantenimiento.getEstado());
            ps.executeUpdate();
        }
    }

    public List<MantenimientoEquipo> listarTodos() throws Exception {
        List<MantenimientoEquipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimiento_equipos ORDER BY fecha DESC";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                MantenimientoEquipo m = new MantenimientoEquipo();
                m.setId(rs.getInt("id"));
                m.setEquipoId(rs.getInt("equipo_id"));
                m.setTipo(rs.getString("tipo"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                m.setEstado(rs.getString("estado"));
                lista.add(m);
            }
        }
        return lista;
    }

    public List<MantenimientoEquipo> listarPorEquipo(int equipoId) throws Exception {
        List<MantenimientoEquipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM mantenimiento_equipos WHERE equipo_id = ? ORDER BY fecha DESC";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, equipoId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                MantenimientoEquipo m = new MantenimientoEquipo();
                m.setId(rs.getInt("id"));
                m.setEquipoId(rs.getInt("equipo_id"));
                m.setTipo(rs.getString("tipo"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                m.setEstado(rs.getString("estado"));
                lista.add(m);
            }
        }
        return lista;
    }

    public MantenimientoEquipo obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM mantenimiento_equipos WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                MantenimientoEquipo m = new MantenimientoEquipo();
                m.setId(rs.getInt("id"));
                m.setEquipoId(rs.getInt("equipo_id"));
                m.setTipo(rs.getString("tipo"));
                m.setDescripcion(rs.getString("descripcion"));
                m.setFecha(rs.getDate("fecha").toLocalDate());
                m.setEstado(rs.getString("estado"));
                return m;
            }
        }
        return null;
    }

    public void actualizar(MantenimientoEquipo mantenimiento) throws Exception {
        String sql = "UPDATE mantenimiento_equipos SET equipo_id=?, tipo=?, descripcion=?, fecha=?, estado=? WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, mantenimiento.getEquipoId());
            ps.setString(2, mantenimiento.getTipo());
            ps.setString(3, mantenimiento.getDescripcion());
            ps.setDate(4, java.sql.Date.valueOf(mantenimiento.getFecha()));
            ps.setString(5, mantenimiento.getEstado());
            ps.setInt(6, mantenimiento.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM mantenimiento_equipos WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerCantidadMantenimientos() throws Exception {
        String sql = "SELECT COUNT(*) as total FROM mantenimiento_equipos";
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