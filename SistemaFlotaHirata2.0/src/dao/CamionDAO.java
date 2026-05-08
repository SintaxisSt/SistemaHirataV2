// dao/CamionDAO.java
package dao;

import config.DatabaseConfig;
import model.Camion;
import java.sql.*;
import java.util.*;

public class CamionDAO {

    public void agregar(Camion camion) throws Exception {
        String sql = "INSERT INTO camiones (patente, marca, modelo, kilometraje) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, camion.getPatente());
            ps.setString(2, camion.getMarca());
            ps.setString(3, camion.getModelo());
            ps.setInt(4, camion.getKilometraje());
            ps.executeUpdate();
        }
    }

    public List<Camion> listarTodos() throws Exception {
        List<Camion> lista = new ArrayList<>();
        String sql = "SELECT * FROM camiones";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Camion c = new Camion();
                c.setId(rs.getInt("id"));
                c.setPatente(rs.getString("patente"));
                c.setMarca(rs.getString("marca"));
                c.setModelo(rs.getString("modelo"));
                c.setKilometraje(rs.getInt("kilometraje"));
                lista.add(c);
            }
        }
        return lista;
    }

    public Camion obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM camiones WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Camion c = new Camion();
                c.setId(rs.getInt("id"));
                c.setPatente(rs.getString("patente"));
                c.setMarca(rs.getString("marca"));
                c.setModelo(rs.getString("modelo"));
                c.setKilometraje(rs.getInt("kilometraje"));
                return c;
            }
        }
        return null;
    }

    public void actualizar(Camion camion) throws Exception {
        String sql = "UPDATE camiones SET patente=?, marca=?, modelo=?, kilometraje=? WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, camion.getPatente());
            ps.setString(2, camion.getMarca());
            ps.setString(3, camion.getModelo());
            ps.setInt(4, camion.getKilometraje());
            ps.setInt(5, camion.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM camiones WHERE id=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int obtenerKilometrajeTotalCamiones() throws Exception {
        String sql = "SELECT SUM(kilometraje) as total FROM camiones";
        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    public int obtenerCantidadCamiones() throws Exception {
        String sql = "SELECT COUNT(*) as total FROM camiones";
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