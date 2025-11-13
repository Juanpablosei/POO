import java.util.Scanner;

public class MenuService {
    private Scanner scanner;

    public MenuService(Scanner scanner) {
        this.scanner = scanner;
    }

    public int mostrarMenuInicial() {
        Utilidades.limpiarPantalla();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      SISTEMA DE GESTIÓN DE TURNOS      ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\nIntegrantes del equipo:");
        System.out.println("Sei Juan Pablo");
        System.out.println("Meynet Luca");
        System.out.println("Arévalo Christopher");
        System.out.println("\n1. Iniciar Sesión");
        System.out.println("2. Registrarse (Nuevo Paciente)");
        System.out.println("0. Salir");
        System.out.print("\nSeleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public int mostrarMenuAdministrador(String nombreUsuario) {
        Utilidades.limpiarPantalla();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE TURNOS         ║");
        System.out.println("║   Usuario: " + String.format("%-28s", nombreUsuario) + "║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Registrar Paciente");
        System.out.println("2. Registrar Médico");
        System.out.println("3. Ver Todos los Turnos");
        System.out.println("4. Listar Pacientes");
        System.out.println("5. Listar Médicos");
        System.out.println("6. Cancelar Turno");
        System.out.println("0. Cerrar Sesión");
        System.out.print("\nSeleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public int mostrarMenuMedico(String nombreUsuario) {
        Utilidades.limpiarPantalla();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE TURNOS         ║");
        System.out.println("║   Usuario: " + String.format("%-28s", nombreUsuario) + "║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Ver Mis Turnos Asignados");
        System.out.println("2. Ver Todos los Turnos");
        System.out.println("3. Listar Pacientes");
        System.out.println("0. Cerrar Sesión");
        System.out.print("\nSeleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public int mostrarMenuPaciente(String nombreUsuario) {
        Utilidades.limpiarPantalla();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GESTIÓN DE TURNOS         ║");
        System.out.println("║   Usuario: " + String.format("%-28s", nombreUsuario) + "║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Solicitar Turno");
        System.out.println("2. Ver Mis Turnos");
        System.out.println("3. Cancelar Mi Turno");
        System.out.println("4. Listar Médicos");
        System.out.println("0. Cerrar Sesión");
        System.out.print("\nSeleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;
    }

    public void mostrarMensajeError(String mensaje) {
        System.out.println("\nERROR: " + mensaje);
    }

    public void mostrarMensajeExito(String mensaje) {
        System.out.println("\n" + mensaje);
    }

    public void mostrarMensajeDespedida() {
        System.out.println("\n¡Hasta luego! Sistema cerrado.");
    }

    public void mostrarOpcionInvalida() {
        System.out.println("\nERROR: Opción inválida. Intente nuevamente.");
    }
}

