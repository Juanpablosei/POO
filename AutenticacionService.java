import java.util.ArrayList;
import java.util.Scanner;

public class AutenticacionService {
    private ArrayList<Paciente> pacientes;
    private ArrayList<Medico> medicos;
    private Scanner scanner;
    private Persona usuarioActual;
    private String tipoUsuario;

    public AutenticacionService(ArrayList<Paciente> pacientes, ArrayList<Medico> medicos, Scanner scanner) {
        this.pacientes = pacientes;
        this.medicos = medicos;
        this.scanner = scanner;
        this.usuarioActual = null;
        this.tipoUsuario = "";
    }

    public boolean iniciarSesion() {
        int intentos = 0;
        final int MAX_INTENTOS = 3;

        Utilidades.limpiarPantalla();
        mostrarDatosPrueba();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            INICIO DE SESIÓN            ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (intentos < MAX_INTENTOS) {
            System.out.print("\nDNI: ");
            String dni = scanner.nextLine();

            while(!validarDNI(dni)){
                System.out.println("\nERROR: DNI inválido. Debe contener solo números y tener entre 6 y 9 dígitos.");
                System.out.print("Por favor, ingrese un DNI válido: ");
                dni = scanner.nextLine();
            }

            System.out.print("Contraseña: ");
            String contrasena = scanner.nextLine();

            Persona persona = autenticarUsuario(dni, contrasena);
            
            if (persona != null) {
                usuarioActual = persona;
                System.out.println("\nSesión iniciada exitosamente.");
                System.out.println("Bienvenido/a: " + persona.getNombre());
                System.out.println("Tipo de usuario: " + tipoUsuario.toUpperCase());
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
                return true;
            } else {
                intentos++;
                System.out.println("\nERROR: DNI o contraseña incorrectos.");
                if (intentos < MAX_INTENTOS) {
                    System.out.println("Intentos restantes: " + (MAX_INTENTOS - intentos));
                } else {
                    System.out.println("\nERROR: Máximo de intentos alcanzado.");
                    System.out.println("Volviendo al menú principal...");
                }
            }
        }

        return false;
    }

    public void registrarseComoPaciente() {
        Utilidades.limpiarPantalla();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        REGISTRO DE NUEVO PACIENTE     ║");
        System.out.println("╚════════════════════════════════════════╝");
        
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
            System.out.println("Por favor, use la opción 'Iniciar Sesión'.");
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
        
        System.out.println("\nRegistro exitoso!");
        System.out.println("Su historia clínica es: " + historiaClinica);
        System.out.println("Ahora puede iniciar sesión con su DNI y contraseña.");
        System.out.println("\nPresione Enter para continuar...");
        scanner.nextLine();
    }

    private Persona autenticarUsuario(String dni, String contrasena) {
        for (Medico m : medicos) {
            if (m.getDni().equals(dni) && m.verificarContrasena(contrasena)) {
                tipoUsuario = "medico";
                return m;
            }
        }

        for (Paciente p : pacientes) {
            if (p.getDni().equals(dni) && p.verificarContrasena(contrasena)) {
                tipoUsuario = "paciente";
                return p;
            }
        }

        if (dni.equals("00000000") && contrasena.equals("admin123")) {
            tipoUsuario = "administrador";
            return new Paciente("Administrador", "00000000", "555-0000", "admin@sistema.com", "admin123", "ADMIN");
        }

        return null;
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

    public Persona getUsuarioActual() {
        return usuarioActual;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public boolean validarDNI(String dni) {
        if (dni == null || !dni.matches("^[0-9]{6,9}$")) {
        return false;
        }
        return true;
    }

    public boolean validarEmail(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            return false;
        }
        return true;
    }

    public boolean validarTelefono(String telefono) {
        if (telefono == null || !telefono.matches("^[0-9+\\-() ]{7,15}$")) {
            return false;
        }
        return true;
    }

    public boolean validarContrasena(String contrasena) {
        if (contrasena == null || contrasena.length() < 6) {
            return false;
        }
        return true;
    }

    public boolean nombreValido(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        return true;
    }

    private void mostrarDatosPrueba() {
        System.out.println("\n========================================");
        System.out.println("         DATOS DE PRUEBA");
        System.out.println("========================================");
        System.out.println("ADMINISTRADOR:");
        System.out.println("  DNI: 00000000 | Contraseña: admin123");
        System.out.println("\nMÉDICOS:");
        System.out.println("  DNI: 12345678 | Contraseña: medico123");
        System.out.println("  DNI: 87654321 | Contraseña: medico456");
        System.out.println("\nPACIENTES:");
        System.out.println("  DNI: 11111111 | Contraseña: paciente123");
        System.out.println("  DNI: 22222222 | Contraseña: paciente456");
        System.out.println("========================================");
    }

}



