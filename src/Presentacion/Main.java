package Presentacion;

import LogicaNegocio.UsuarioService;
import LogicaNegocio.AccesoService;
import Entidades.Usuario;
import Entidades.Acceso;
import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static UsuarioService usuarioService = new UsuarioService();
    private static AccesoService accesoService = new AccesoService();

    public static int leerOpcion(int min, int max) {
        while (true) {
            try {
                System.out.print("Elija opcion (" + min + "-" + max + "): ");
                int op = Integer.parseInt(scanner.nextLine().trim());
                if (op >= min && op <= max) return op;
                System.out.println("Opcion fuera de rango (" + min + "-" + max + ").");
            } catch (NumberFormatException e) {
                System.out.println("Input invalido. Ingrese un numero entero.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Sistema de Control de Acceso a Laboratorio ===");
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion(0, 3);
            switch (opcion) {
                case 1 -> gestionUsuarios();
                case 2 -> gestionAccesos();
                case 3 -> reportes();
                case 0 -> System.out.println("Gracias por usar el sistema!");
            }
        } while (opcion != 0);
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Gestion de usuarios");
        System.out.println("2. Registro de accesos");
        System.out.println("3. Reportes");
        System.out.println("0. Salir");
    }

    private static void gestionUsuarios() {
        int op;
        do {
            System.out.println("\n--- Gestion de Usuarios ---");
            System.out.println("1. Listar todos");
            System.out.println("2. Registrar nuevo");
            System.out.println("3. Eliminar");
            System.out.println("4. Buscar por ID");
            System.out.println("0. Volver al menu principal");
            op = leerOpcion(0, 4);
            switch (op) {
                case 1 -> {
                    List<Usuario> users = usuarioService.listar();
                    if (users.isEmpty()) {
                        System.out.println("No hay usuarios registrados.");
                    } else {
                        System.out.println("\nLista de usuarios:");
                        users.forEach(u -> System.out.println("- " + u.getId() + " | " + u.getNombre() + " | " + u.getRol()));
                    }
                }
                case 2 -> registrarUsuario();
                case 3 -> eliminarUsuario();
                case 4 -> buscarUsuario();
                case 0 -> System.out.println("Volviendo...");
            }
        } while (op != 0);
    }

    private static void registrarUsuario() {
        System.out.print("ID (unico): ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID no puede estar vacio.");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("Nombre no puede estar vacio.");
            return;
        }
        Usuario.Rol rol = null;
        while (rol == null) {
            try {
                System.out.print("Rol (ESTUDIANTE o DOCENTE): ");
                rol = Usuario.Rol.valueOf(scanner.nextLine().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Rol invalido. Debe ser ESTUDIANTE o DOCENTE.");
            }
        }
        Usuario u = new Usuario(id, nombre, rol);
        if (usuarioService.registrar(u)) {
            System.out.println("Usuario '" + id + "' registrado exitosamente.");
        } else {
            System.out.println("Error: ID ya existe o datos invalidos.");
        }
    }

    private static void eliminarUsuario() {
        System.out.print("ID a eliminar: ");
        String id = scanner.nextLine().trim();
        if (usuarioService.eliminar(id)) {
            System.out.println("Usuario eliminado.");
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    private static void buscarUsuario() {
        System.out.print("ID a buscar: ");
        String id = scanner.nextLine().trim();
        Usuario u = usuarioService.buscar(id);
        if (u != null) {
            System.out.println("Encontrado: " + u);
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    private static void gestionAccesos() {
        int op;
        do {
            System.out.println("\n--- Registro de Accesos ---");
            System.out.println("1. Registrar entrada");
            System.out.println("2. Registrar salida");
            System.out.println("0. Volver al menu principal");
            op = leerOpcion(0, 2);
            if (op == 0) break;
            System.out.print("ID del usuario: ");
            String id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("ID no puede estar vacio.");
                continue;
            }
            if (op == 1) {
                if (accesoService.registrarEntrada(id)) {
                    System.out.println("Entrada registrada.");
                } else {
                    System.out.println("Error en entrada (usuario inexistente o ya tiene entrada abierta).");
                }
            } else {
                if (accesoService.registrarSalida(id)) {
                    System.out.println("Salida registrada.");
                } else {
                    System.out.println("Error en salida (no tiene entrada abierta).");
                }
            }
        } while (true);
    }

    private static void reportes() {
        System.out.println("\n--- Reportes ---");
        System.out.print("ID del usuario para reporte: ");
        String id = scanner.nextLine().trim();
        List<Acceso> hist = accesoService.historial(id);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        if (hist.isEmpty()) {
            System.out.println("No hay accesos para el usuario '" + id + "'.");
        } else {
            System.out.println("\nHistorial de accesos:");
            for (Acceso a : hist) {
                String salida = a.getFechaSalida() != null ? " - " + a.getFechaSalida().format(fmt) : " (ABIERTO)";
                System.out.println(a.getFechaEntrada().format(fmt) + salida);
            }
        }
        System.out.println("Tiempo total en laboratorio: " + accesoService.tiempoTotalMinutos(id) + " minutos.");
        System.out.println("Presione Enter para continuar...");
        scanner.nextLine();
    }
}

