import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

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

        String fecha = "";
        boolean fechaValida = false;
        while (!fechaValida) {
            System.out.print("Fecha (DD/MM/AAAA): ");
            fecha = scanner.nextLine();
            if (validarFecha(fecha)) {
                fechaValida = true;
            } else {
                System.out.println("\nERROR: Fecha inválida. Debe tener el formato DD/MM/AAAA y ser una fecha válida.");
                System.out.println("La fecha no puede ser anterior a hoy.");
            }
        }
        
        String hora = "";
        boolean horaValida = false;
        while (!horaValida) {
            System.out.print("Hora (HH:MM): ");
            hora = scanner.nextLine();
            if (validarHora(hora)) {
                horaValida = true;
            } else {
                System.out.println("\nERROR: Hora inválida. Debe tener el formato HH:MM (24 horas).");
                System.out.println("Ejemplo: 09:00, 14:30, 18:45");
            }
        }

        boolean exito = paciente.solicitarTurno(agenda, medico, fecha, hora);
        if (!exito) {
            System.out.println("\nADVERTENCIA: No se pudo crear el turno. Verifique que no haya conflictos de horarios.");
        }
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
            System.out.println("\nNo tiene turnos activos en este momento.");
            System.out.println("\nPuede solicitar un turno desde el menú principal.");
            System.out.println("   Opción: 1. Solicitar Turno");
        } else {
            System.out.println("\nTotal de turnos activos: " + misTurnos.size());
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
    
    private boolean validarFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return false;
        }
        
        // Validar formato DD/MM/AAAA
        if (!fecha.matches("^\\d{2}/\\d{2}/\\d{4}$")) {
            return false;
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaIngresada = LocalDate.parse(fecha, formatter);
            LocalDate hoy = LocalDate.now();
            
            // Validar que la fecha no sea anterior a hoy
            if (fechaIngresada.isBefore(hoy)) {
                return false;
            }
            
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    private boolean validarHora(String hora) {
        if (hora == null || hora.trim().isEmpty()) {
            return false;
        }
        
        // Validar formato HH:MM
        if (!hora.matches("^\\d{2}:\\d{2}$")) {
            return false;
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime horaIngresada = LocalTime.parse(hora, formatter);
            
            // Validar que la hora esté en el rango válido (00:00 a 23:59)
            int horas = horaIngresada.getHour();
            int minutos = horaIngresada.getMinute();
            
            if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59) {
                return false;
            }
            
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}

