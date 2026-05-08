// dao/EquipoDAO.java
package dao;

import config.DatabaseConfig;
import model.Equipo;
import java.sql.*;
import java.util.*;

public class EquipoDAO {

    public void agregar(Equipo equipo) throws Exception {
        String sql = "INSERT INTO equipos (nombre, tipo, estado) VALUES (?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, equipo.getNombre());
            ps.setString(2, equipo.getTipo());
            ps.setString(3, equipo.getEstado());
            ps.executeUpdate();
        }
    }

    public List<Equipo> listarTodos() throws Exception {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipos";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Equipo e = new Equipo();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setTipo(rs.getString("tipo"));
                e.setEstado(rs.getString("estado"));
                lista.add(e);
            }
        }
        return lista;
    }

    public Equipo obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM equipos WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Equipo e = new Equipo();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setTipo(rs.getString("tipo"));
                e.setEstado(rs.getString("estado"));
                return e;
            }
        }
        return null;
    }

    public void actualizar(Equipo equipo) throws Exception {
        String sql = "UPDATE equipos SET nombre=?, tipo=?, estado=? WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, equipo.getNombre());
            ps.setString(2, equipo.getTipo());
            ps.setString(3, equipo.getEstado());
            ps.setInt(4, equipo.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM equipos WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerCantidadEquipos() throws Exception {
        String sql = "SELECT COUNT(*) as total FROM equipos";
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