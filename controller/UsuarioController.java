package controller;

import dao.UsuarioDAO;
import model.Usuario;

public class UsuarioController {
    private final UsuarioDAO dao;

    public UsuarioController() {
        dao = new UsuarioDAO();
    }

    public boolean registrarUsuario(Usuario u) {
        if (dao.buscarPorIdentificacion(u.getIdentificacion()) != null) {
            return false; // Ya existe
        }
        return dao.registrar(u);
    }

    public Usuario login(String id, String contrasena) {
        Usuario u = dao.buscarPorIdentificacion(id);
        if (u != null && u.getContrasena().equals(contrasena)) {
            return u;
        }
        return null;
    }
}
