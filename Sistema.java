import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {
    private ArrayList<Paciente> pacientes;
    private ArrayList<Medico> medicos;
    private Agenda agenda;
    private Scanner scanner;
    
    private AutenticacionService autenticacionService;
    private MenuService menuService;
    private GestorTurnos gestorTurnos;
    private GestorPersonas gestorPersonas;

    public Sistema() {
        this.pacientes = new ArrayList<>();
        this.medicos = new ArrayList<>();
        this.agenda = new Agenda();
        this.scanner = new Scanner(System.in);
        
        this.autenticacionService = new AutenticacionService(pacientes, medicos, scanner);
        this.menuService = new MenuService(scanner);
        this.gestorTurnos = new GestorTurnos(agenda, scanner);
        this.gestorPersonas = new GestorPersonas(pacientes, medicos, scanner);
    }

    public void iniciar() {
        gestorPersonas.cargarDatosPrueba();
        mostrarMenuInicial();
    }

    private void mostrarMenuInicial() {
        boolean salir = false;

        while (!salir) {
            int opcion = menuService.mostrarMenuInicial();

            switch (opcion) {
                case 1:
                    if (autenticacionService.iniciarSesion()) {
                        mostrarMenuPrincipal();
                    }
                    break;
                case 2:
                    autenticacionService.registrarseComoPaciente();
                    break;
                case 0:
                    menuService.mostrarMensajeDespedida();
                    salir = true;
                    break;
                default:
                    menuService.mostrarOpcionInvalida();
            }
        }
    }

    private void mostrarMenuPrincipal() {
        int opcion;
        Persona usuarioActual = autenticacionService.getUsuarioActual();
        String tipoUsuario = autenticacionService.getTipoUsuario();

        do {
            if (tipoUsuario.equals("administrador")) {
                opcion = menuService.mostrarMenuAdministrador(usuarioActual.getNombre());
                ejecutarOpcionAdministrador(opcion);
            } else if (tipoUsuario.equals("medico")) {
                opcion = menuService.mostrarMenuMedico(usuarioActual.getNombre());
                ejecutarOpcionMedico(opcion, (Medico) usuarioActual);
            } else {
                opcion = menuService.mostrarMenuPaciente(usuarioActual.getNombre());
                ejecutarOpcionPaciente(opcion, (Paciente) usuarioActual);
            }

            if (opcion == 0) {
                Utilidades.limpiarPantalla();
                System.out.println("\n✓ Sesión cerrada correctamente.");
                System.out.println("Volviendo al menú principal...");
                Utilidades.pausar();
            }
        } while (opcion != 0);
    }

    private void ejecutarOpcionAdministrador(int opcion) {
        switch (opcion) {
            case 1:
                Utilidades.limpiarPantalla();
                gestorPersonas.registrarPaciente();
                Utilidades.pausar();
                break;
            case 2:
                Utilidades.limpiarPantalla();
                gestorPersonas.registrarMedico();
                Utilidades.pausar();
                break;
            case 3:
                Utilidades.limpiarPantalla();
                gestorTurnos.verTodosTurnos();
                Utilidades.pausar();
                break;
            case 4:
                Utilidades.limpiarPantalla();
                gestorPersonas.listarPacientes();
                Utilidades.pausar();
                break;
            case 5:
                Utilidades.limpiarPantalla();
                gestorPersonas.listarMedicos();
                Utilidades.pausar();
                break;
            case 6:
                Utilidades.limpiarPantalla();
                gestorTurnos.cancelarTurno();
                Utilidades.pausar();
                break;
            case 0:
                break;
            default:
                menuService.mostrarOpcionInvalida();
                Utilidades.pausar();
        }
    }

    private void ejecutarOpcionMedico(int opcion, Medico medico) {
        switch (opcion) {
            case 1:
                Utilidades.limpiarPantalla();
                medico.verTurnosAsignados(agenda);
                Utilidades.pausar();
                break;
            case 2:
                Utilidades.limpiarPantalla();
                gestorTurnos.verTodosTurnos();
                Utilidades.pausar();
                break;
            case 3:
                Utilidades.limpiarPantalla();
                gestorPersonas.listarPacientes();
                Utilidades.pausar();
                break;
            case 0:
                break;
            default:
                menuService.mostrarOpcionInvalida();
                Utilidades.pausar();
        }
    }

    private void ejecutarOpcionPaciente(int opcion, Paciente paciente) {
        switch (opcion) {
            case 1:
                Utilidades.limpiarPantalla();
                gestorTurnos.solicitarTurnoPaciente(paciente, medicos);
                Utilidades.pausar();
                break;
            case 2:
                Utilidades.limpiarPantalla();
                gestorTurnos.verTurnosPaciente(paciente);
                Utilidades.pausar();
                break;
            case 3:
                Utilidades.limpiarPantalla();
                gestorTurnos.cancelarTurnoPaciente(paciente);
                Utilidades.pausar();
                break;
            case 4:
                Utilidades.limpiarPantalla();
                gestorPersonas.listarMedicos();
                Utilidades.pausar();
                break;
            case 0:
                break;
            default:
                menuService.mostrarOpcionInvalida();
                Utilidades.pausar();
        }
    }
}

