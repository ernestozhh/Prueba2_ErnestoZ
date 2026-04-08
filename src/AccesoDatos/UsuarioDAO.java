package AccesoDatos;

import Entidades.Usuario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UsuarioDAO {
    private static final String FILE_PATH = "data/usuarios.txt";

    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        try {
            Path path = Paths.get(FILE_PATH);
            Files.createDirectories(path.getParent());
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                Usuario u = Usuario.fromString(line);
                if (u != null) usuarios.add(u);
            }
        } catch (IOException e) {
            System.err.println("Error leyendo usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    public void guardar(Usuario usuario) {
        List<Usuario> usuarios = listar();
        usuarios.removeIf(u -> u.getId().equals(usuario.getId())); // Update if exists
        usuarios.add(usuario);
        guardarLista(usuarios);
    }

    public void eliminar(String id) {
        List<Usuario> usuarios = listar();
        usuarios.removeIf(u -> u.getId().equals(id));
        guardarLista(usuarios);
    }

    public Usuario buscar(String id) {
        return listar().stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }

    private void guardarLista(List<Usuario> usuarios) {
        try {
            Path path = Paths.get(FILE_PATH);
            Files.createDirectories(path.getParent());
            List<String> lines = usuarios.stream().map(Usuario::toString).collect(Collectors.toList());
            Files.write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error guardando usuarios: " + e.getMessage());
        }
    }
}

