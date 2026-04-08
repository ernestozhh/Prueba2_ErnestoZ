package LogicaNegocio;

import AccesoDatos.AccesoDAO;
import Entidades.Acceso;
import java.time.LocalDateTime;
import java.util.List;

public class AccesoService {
    private AccesoDAO dao = new AccesoDAO();

    public boolean registrarEntrada(String idUsuario) {
        UsuarioService us = new UsuarioService();
        if (us.buscar(idUsuario) == null) {
            System.out.println("Usuario no existe.");
            return false;
        }
        Acceso ultimo = dao.getUltimoAcceso(idUsuario);
        if (ultimo != null) {
            System.out.println("Ya tiene entrada sin salida.");
            return false;
        }
        Acceso acceso = new Acceso(idUsuario, LocalDateTime.now());
        dao.guardar(acceso);
        return true;
    }

    public boolean registrarSalida(String idUsuario) {
        Acceso ultimo = dao.getUltimoAcceso(idUsuario);
        if (ultimo == null) {
            System.out.println("No tiene entrada previa.");
            return false;
        }
        ultimo.setFechaSalida(LocalDateTime.now());
        dao.guardar(ultimo);
        return true;
    }

    public List<Acceso> historial(String idUsuario) {
        return dao.listarPorUsuario(idUsuario);
    }

    public long tiempoTotalMinutos(String idUsuario) {
        List<Acceso> accesos = historial(idUsuario);
        return accesos.stream()
                .filter(a -> a.getFechaSalida() != null)
                .mapToLong(Acceso::getTiempoTotalMinutos)
                .sum();
    }
}

