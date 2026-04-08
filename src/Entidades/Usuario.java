package Entidades;

public class Usuario {
    private String id;
    private String nombre;
    private Rol rol;

    public enum Rol {
        ESTUDIANTE, DOCENTE
    }

    public Usuario() {}

    public Usuario(String id, String nombre, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public String toString() {
        return id + "|" + nombre + "|" + rol.name();
    }

    public static Usuario fromString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 3) return null;
        Usuario u = new Usuario();
        u.setId(parts[0]);
        u.setNombre(parts[1]);
        u.setRol(Rol.valueOf(parts[2]));
        return u;
    }
}

