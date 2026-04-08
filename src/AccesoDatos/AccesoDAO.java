package AccesoDatos;

import Entidades.Acceso;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AccesoDAO {
    private static final String FILE_PATH = "data/accesos.txt";

    public List<Acceso> listar() {
        List<Acceso> accesos = new ArrayList<>();
        try {
            Path path = Paths.get(FILE_PATH);
            Files.createDirectories(path.getParent());
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                Acceso a = Acceso.fromString(line);
                if (a != null) accesos.add(a);
            }
        } catch (IOException e) {
            System.err.println("Error leyendo accesos: " + e.getMessage());
        }
        return accesos;
    }

    public void guardar(Acceso acceso) {
        List<Acceso> accesos = listar();
        // Update if matching idUsuario without salida
        accesos.removeIf(a -> a.getIdUsuario().equals(acceso.getIdUsuario()) && a.getFechaSalida() == null);
        if (acceso.getFechaSalida() != null) {
            // Find matching entry
            accesos.stream().filter(a -> a.getIdUsuario().equals(acceso.getIdUsuario()) && a.getFechaEntrada().equals(acceso.getFechaEntrada()))
                   .forEach(a -> a.setFechaSalida(acceso.getFechaSalida()));
        } else {
            accesos.add(acceso);
        }
        guardarLista(accesos);
    }

    public List<Acceso> listarPorUsuario(String idUsuario) {
        return listar().stream().filter(a -> a.getIdUsuario().equals(idUsuario)).collect(Collectors.toList());
    }

    public Acceso getUltimoAcceso(String idUsuario) {
        List<Acceso> accesosUser = listarPorUsuario(idUsuario);
        return accesosUser.stream()
                .filter(a -> a.getFechaSalida() == null)
                .max((a1, a2) -> a1.getFechaEntrada().compareTo(a2.getFechaEntrada()))
                .orElse(null);
    }

    private void guardarLista(List<Acceso> accesos) {
        try {
            Path path = Paths.get(FILE_PATH);
            Files.createDirectories(path.getParent());
            List<String> lines = accesos.stream().map(Acceso::toString).collect(Collectors.toList());
            Files.write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error guardando accesos: " + e.getMessage());
        }
    }
}

