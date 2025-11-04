import java.util.ArrayList;
import java.util.Scanner;

public class GestorPersonas {
    private ArrayList<Paciente> pacientes;
    private ArrayList<Medico> medicos;
    private Scanner scanner;

    public GestorPersonas(ArrayList<Paciente> pacientes, ArrayList<Medico> medicos, Scanner scanner) {
        this.pacientes = pacientes;
        this.medicos = medicos;
        this.scanner = scanner;
    }

    public void registrarPaciente() {
        System.out.println("\n=== REGISTRO DE PACIENTE ===");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();
        System.out.print("Historia Clínica: ");
        String historia = scanner.nextLine();

        Paciente nuevoPaciente = new Paciente(nombre, dni, telefono, email, contrasena, historia);
        pacientes.add(nuevoPaciente);
        System.out.println("\n✓ Paciente registrado exitosamente.");
    }

    public void registrarMedico() {
        System.out.println("\n=== REGISTRO DE MÉDICO ===");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();

        Medico nuevoMedico = new Medico(nombre, dni, telefono, email, contrasena, especialidad, matricula);
        medicos.add(nuevoMedico);
        System.out.println("\n✓ Médico registrado exitosamente.");
    }

    public void listarPacientes() {
        System.out.println("\n======= LISTA DE PACIENTES =======");
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
        } else {
            for (Paciente p : pacientes) {
                p.mostrarDatos();
            }
        }
        System.out.println("==================================");
    }

    public void listarMedicos() {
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

    public void cargarDatosPrueba() {
        Medico med1 = new Medico("Dr. Carlos Pérez", "12345678", "555-1001", "cperez@clinica.com", "medico123", "Cardiología", "MP-1001");
        Medico med2 = new Medico("Dra. Ana García", "87654321", "555-1002", "agarcia@clinica.com", "medico456", "Pediatría", "MP-1002");
        medicos.add(med1);
        medicos.add(med2);

        Paciente pac1 = new Paciente("Juan López", "11111111", "555-2001", "jlopez@email.com", "paciente123", "HC-001");
        Paciente pac2 = new Paciente("María Rodríguez", "22222222", "555-2002", "mrodriguez@email.com", "paciente456", "HC-002");
        pacientes.add(pac1);
        pacientes.add(pac2);

        System.out.println("\n========================================");
        System.out.println("    DATOS DE PRUEBA CARGADOS 2");
        System.out.println("========================================");
        System.out.println("ADMINISTRADOR:");
        System.out.println("  DNI: admin | Contraseña: admin123");
        System.out.println("\nMÉDICOS:");
        System.out.println("  DNI: 12345678 | Contraseña: medico123");
        System.out.println("  DNI: 87654321 | Contraseña: medico456");
        System.out.println("\nPACIENTES:");
        System.out.println("  DNI: 11111111 | Contraseña: paciente123");
        System.out.println("  DNI: 22222222 | Contraseña: paciente456");
        System.out.println("========================================\n");
    }
}

