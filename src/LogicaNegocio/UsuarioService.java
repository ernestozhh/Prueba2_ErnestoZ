package LogicaNegocio;

import AccesoDatos.UsuarioDAO;
import Entidades.Usuario;

public class UsuarioService {
    private UsuarioDAO dao = new UsuarioDAO();

    public boolean registrar(Usuario usuario) {
        if (usuario.getId() == null || usuario.getId().isEmpty() || 
            usuario.getNombre() == null || usuario.getNombre().isEmpty()) {
            return false;
        }
        if (dao.buscar(usuario.getId()) != null) {
            return false; // ID duplicado
        }
        dao.guardar(usuario);
        return true;
    }

    public java.util.List<Usuario> listar() {
        return dao.listar();
    }

    public boolean eliminar(String id) {
        if (dao.buscar(id) == null) return false;
        // Check no accesos pendientes? Optional for now
        dao.eliminar(id);
        return true;
    }

    public Usuario buscar(String id) {
        return dao.buscar(id);
    }
}

