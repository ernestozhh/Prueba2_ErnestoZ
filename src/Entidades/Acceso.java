package Entidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Acceso {
    private String idUsuario;
    private LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;

    public Acceso() {}

    public Acceso(String idUsuario, LocalDateTime fechaEntrada) {
        this.idUsuario = idUsuario;
        this.fechaEntrada = fechaEntrada;
    }

    // Getters and setters
    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }
    public LocalDateTime getFechaEntrada() { return fechaEntrada; }
    public void setFechaEntrada(LocalDateTime fechaEntrada) { this.fechaEntrada = fechaEntrada; }
    public LocalDateTime getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDateTime fechaSalida) { this.fechaSalida = fechaSalida; }

    public long getTiempoTotalMinutos() {
        if (fechaSalida == null) return 0;
        return java.time.Duration.between(fechaEntrada, fechaSalida).toMinutes();
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String salidaStr = fechaSalida != null ? fechaSalida.format(fmt) : "";
        return idUsuario + "|" + fechaEntrada.format(fmt) + "|" + salidaStr;
    }

    public static Acceso fromString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 2) return null;
        Acceso a = new Acceso();
        a.setIdUsuario(parts[0]);
        a.setFechaEntrada(LocalDateTime.parse(parts[1], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        if (parts.length > 2 && !parts[2].isEmpty()) {
            a.setFechaSalida(LocalDateTime.parse(parts[2], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        }
        return a;
    }
}

