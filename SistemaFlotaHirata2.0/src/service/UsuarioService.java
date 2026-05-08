// service/UsuarioService.java
package service;

import dao.UsuarioDAO;
import model.Usuario;

public class UsuarioService {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario autenticar(String usuario, String password) throws Exception {
        if (usuario == null || usuario.isEmpty() || password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Usuario y contraseña requeridos");
        }
        Usuario u = usuarioDAO.validarLogin(usuario, password);
        if (u == null) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }
        return u;
    }

    public Usuario obtenerUsuario(int id) throws Exception {
        return usuarioDAO.obtenerPorId(id);
    }

    public void crearUsuario(Usuario usuario) throws Exception {
        if (usuario.getUsuario() == null || usuario.getUsuario().isEmpty()) {
            throw new IllegalArgumentException("El usuario no puede estar vacío");
        }
        usuarioDAO.agregar(usuario);
    }
}