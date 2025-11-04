import java.util.ArrayList;
import java.util.Scanner;

public class GestorTurnos {
    private Agenda agenda;
    private Scanner scanner;

    public GestorTurnos(Agenda agenda, Scanner scanner) {
        this.agenda = agenda;
        this.scanner = scanner;
    }

    public void solicitarTurnoPaciente(Paciente paciente, ArrayList<Medico> medicos) {
        System.out.println("\n=== SOLICITAR TURNO ===");
        
        if (medicos.isEmpty()) {
            System.out.println("No hay médicos disponibles.");
            return;
        }

        listarMedicos(medicos);
        System.out.print("DNI del médico: ");
        String dniMedico = scanner.nextLine();
        Medico medico = buscarMedico(dniMedico, medicos);

        if (medico == null) {
            System.out.println("Médico no encontrado.");
            return;
        }

        System.out.print("Fecha (DD/MM/AAAA): ");
        String fecha = scanner.nextLine();
        System.out.print("Hora (HH:MM): ");
        String hora = scanner.nextLine();

        paciente.solicitarTurno(agenda, medico, fecha, hora);
    }

    public void verTurnosPaciente(Paciente paciente) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            MIS TURNOS                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        ArrayList<Turno> misTurnos = new ArrayList<>();
        
        for (Turno turno : agenda.getListaTurnos()) {
            if (turno.getPaciente().getDni().equals(paciente.getDni()) && 
                turno.getEstado().equals("ACTIVO")) {
                misTurnos.add(turno);
            }
        }
        
        if (misTurnos.isEmpty()) {
            System.out.println("\n📅 No tiene turnos activos en este momento.");
            System.out.println("\nℹ️  Puede solicitar un turno desde el menú principal.");
            System.out.println("   Opción: 1. Solicitar Turno");
        } else {
            System.out.println("\n📋 Total de turnos activos: " + misTurnos.size());
            for (Turno turno : misTurnos) {
                turno.mostrarDatos();
            }
        }
        System.out.println("\n" + "=".repeat(44));
    }

    public void cancelarTurnoPaciente(Paciente paciente) {
        System.out.println("\n=== CANCELAR MI TURNO ===");
        System.out.print("Fecha del turno (DD/MM/AAAA): ");
        String fecha = scanner.nextLine();

        Turno turno = agenda.buscarTurno(paciente.getDni(), fecha);
        if (turno != null) {
            turno.cancelarTurno();
        } else {
            System.out.println("Turno no encontrado.");
        }
    }

    public void cancelarTurno() {
        System.out.println("\n=== CANCELAR TURNO ===");
        System.out.print("DNI del paciente: ");
        String dni = scanner.nextLine();
        System.out.print("Fecha del turno (DD/MM/AAAA): ");
        String fecha = scanner.nextLine();

        Turno turno = agenda.buscarTurno(dni, fecha);
        if (turno != null) {
            turno.cancelarTurno();
        } else {
            System.out.println("Turno no encontrado.");
        }
    }

    public void verTodosTurnos() {
        agenda.mostrarTurnosActivos();
    }

    private Medico buscarMedico(String dni, ArrayList<Medico> medicos) {
        for (Medico m : medicos) {
            if (m.getDni().equals(dni)) {
                return m;
            }
        }
        return null;
    }

    private void listarMedicos(ArrayList<Medico> medicos) {
        System.out.println("\n======= LISTA DE MÉDICOS =======");
        if (medicos.isEmpty()) {
            System.out.println("No hay médicos registrados.");
        } else {
            for (Medico m : medicos) {
                m.mostrarDatos();
            }
        }
        System.out.println("================================");
    }
}

