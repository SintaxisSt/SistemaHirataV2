// dao/UsuarioDAO.java
package dao;

import config.DatabaseConfig;
import model.Usuario;
import java.sql.*;

public class UsuarioDAO {

    public Usuario validarLogin(String usuario, String password) throws Exception {
        String sql = "SELECT * FROM usuarios WHERE TRIM(usuario)=? AND TRIM(password)=?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario.trim());
            ps.setString(2, password.trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setRol(rs.getString("rol"));
                return u;
            }
        }
        return null;
    }

    public Usuario obtenerPorId(int id) throws Exception {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setRol(rs.getString("rol"));
                return u;
            }
        }
        return null;
    }

    public void agregar(Usuario usuario) throws Exception {
        String sql = "INSERT INTO usuarios (usuario, password, rol) VALUES (?, ?, ?)";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario.getUsuario());
            ps.setString(2, "1234"); // Por defecto
            ps.setString(3, usuario.getRol());
            ps.executeUpdate();
        }
    }
}