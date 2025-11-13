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
        
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        while(!nombreValido(nombre)){
            System.out.println("\nERROR: Nombre inválido. No puede estar vacío.");
            System.out.print("Por favor, ingrese un nombre válido: ");
            nombre = scanner.nextLine();
        }
        
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        while(!validarDNI(dni)){
            System.out.println("\nERROR: DNI inválido. Debe contener solo números y tener entre 6 y 9 dígitos.");
            System.out.print("Por favor, ingrese un DNI válido: ");
            dni = scanner.nextLine();
        }
        
        if (buscarPaciente(dni) != null || buscarMedico(dni) != null) {
            System.out.println("\nERROR: El DNI ya está registrado en el sistema.");
            System.out.println("\nPresione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        while(!validarTelefono(telefono)){
            System.out.println("\nERROR: Teléfono inválido. Debe contener solo números y puede incluir +, -, (, ), y espacios.");
            System.out.print("Por favor, ingrese un teléfono válido: ");
            telefono = scanner.nextLine();
        }
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        while (!validarEmail(email)){
            System.out.println("\nERROR: Email inválido. Por favor, ingrese un email válido.");
            System.out.print("Email: ");
            email = scanner.nextLine();
        }
        
        String contrasena = "";
        boolean contrasenasCoinciden = false;
        
        while (!contrasenasCoinciden) {
            System.out.print("Crear contraseña: ");
            contrasena = scanner.nextLine();
            while (!validarContrasena(contrasena)){
                System.out.println("\nERROR: Contraseña inválida. Debe tener al menos 6 caracteres.");
                System.out.print("Por favor, ingrese una contraseña válida: ");
                contrasena = scanner.nextLine();
            }
            
            System.out.print("Confirmar contraseña: ");
            String confirmarContrasena = scanner.nextLine();
            while (!validarContrasena(confirmarContrasena)){
                System.out.println("\nERROR: Contraseña inválida. Debe tener al menos 6 caracteres.");
                System.out.print("Por favor, ingrese una contraseña válida: ");
                confirmarContrasena = scanner.nextLine();
            }
            
            if (contrasena.equals(confirmarContrasena)) {
                contrasenasCoinciden = true;
            } else {
                System.out.println("\nERROR: Las contraseñas no coinciden. Intente nuevamente.\n");
            }
        }
        
        String historiaClinica = "HC-" + String.format("%03d", pacientes.size() + 1);
        
        Paciente nuevoPaciente = new Paciente(nombre, dni, telefono, email, contrasena, historiaClinica);
        pacientes.add(nuevoPaciente);
        System.out.println("\nPaciente registrado exitosamente.");
        System.out.println("Historia clínica asignada: " + historiaClinica);
    }

    public void registrarMedico() {
        System.out.println("\n=== REGISTRO DE MÉDICO ===");
        
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        while(!nombreValido(nombre)){
            System.out.println("\nERROR: Nombre inválido. No puede estar vacío.");
            System.out.print("Por favor, ingrese un nombre válido: ");
            nombre = scanner.nextLine();
        }
        
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        while(!validarDNI(dni)){
            System.out.println("\nERROR: DNI inválido. Debe contener solo números y tener entre 6 y 9 dígitos.");
            System.out.print("Por favor, ingrese un DNI válido: ");
            dni = scanner.nextLine();
        }
        
        if (buscarPaciente(dni) != null || buscarMedico(dni) != null) {
            System.out.println("\nERROR: El DNI ya está registrado en el sistema.");
            System.out.println("\nPresione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        while(!validarTelefono(telefono)){
            System.out.println("\nERROR: Teléfono inválido. Debe contener solo números y puede incluir +, -, (, ), y espacios.");
            System.out.print("Por favor, ingrese un teléfono válido: ");
            telefono = scanner.nextLine();
        }
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        while (!validarEmail(email)){
            System.out.println("\nERROR: Email inválido. Por favor, ingrese un email válido.");
            System.out.print("Email: ");
            email = scanner.nextLine();
        }
        
        String contrasena = "";
        boolean contrasenasCoinciden = false;
        
        while (!contrasenasCoinciden) {
            System.out.print("Crear contraseña: ");
            contrasena = scanner.nextLine();
            while (!validarContrasena(contrasena)){
                System.out.println("\nERROR: Contraseña inválida. Debe tener al menos 6 caracteres.");
                System.out.print("Por favor, ingrese una contraseña válida: ");
                contrasena = scanner.nextLine();
            }
            
            System.out.print("Confirmar contraseña: ");
            String confirmarContrasena = scanner.nextLine();
            while (!validarContrasena(confirmarContrasena)){
                System.out.println("\nERROR: Contraseña inválida. Debe tener al menos 6 caracteres.");
                System.out.print("Por favor, ingrese una contraseña válida: ");
                confirmarContrasena = scanner.nextLine();
            }
            
            if (contrasena.equals(confirmarContrasena)) {
                contrasenasCoinciden = true;
            } else {
                System.out.println("\nERROR: Las contraseñas no coinciden. Intente nuevamente.\n");
            }
        }
        
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();
        while(especialidad == null || especialidad.trim().isEmpty()){
            System.out.println("\nERROR: Especialidad inválida. No puede estar vacía.");
            System.out.print("Por favor, ingrese una especialidad válida: ");
            especialidad = scanner.nextLine();
        }
        
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        while(matricula == null || matricula.trim().isEmpty()){
            System.out.println("\nERROR: Matrícula inválida. No puede estar vacía.");
            System.out.print("Por favor, ingrese una matrícula válida: ");
            matricula = scanner.nextLine();
        }

        Medico nuevoMedico = new Medico(nombre, dni, telefono, email, contrasena, especialidad, matricula);
        medicos.add(nuevoMedico);
        System.out.println("\nMédico registrado exitosamente.");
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
    }
    
    private Paciente buscarPaciente(String dni) {
        for (Paciente p : pacientes) {
            if (p.getDni().equals(dni)) {
                return p;
            }
        }
        return null;
    }
    
    private Medico buscarMedico(String dni) {
        for (Medico m : medicos) {
            if (m.getDni().equals(dni)) {
                return m;
            }
        }
        return null;
    }
    
    private boolean validarDNI(String dni) {
        if (dni == null || !dni.matches("^[0-9]{6,9}$")) {
            return false;
        }
        return true;
    }
    
    private boolean validarEmail(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            return false;
        }
        return true;
    }
    
    private boolean validarTelefono(String telefono) {
        if (telefono == null || !telefono.matches("^[0-9+\\-() ]{7,15}$")) {
            return false;
        }
        return true;
    }
    
    private boolean validarContrasena(String contrasena) {
        if (contrasena == null || contrasena.length() < 6) {
            return false;
        }
        return true;
    }
    
    private boolean nombreValido(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        return true;
    }
}

