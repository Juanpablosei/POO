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
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║           INICIO DE SESIÓN             ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (intentos < MAX_INTENTOS) {
            System.out.print("\nDNI: ");
            String dni = scanner.nextLine();
            System.out.print("Contraseña: ");
            String contrasena = scanner.nextLine();

            Persona persona = autenticarUsuario(dni, contrasena);
            
            if (persona != null) {
                usuarioActual = persona;
                System.out.println("\n✓ Sesión iniciada exitosamente.");
                System.out.println("Bienvenido/a: " + persona.getNombre());
                System.out.println("Tipo de usuario: " + tipoUsuario.toUpperCase());
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
                return true;
            } else {
                intentos++;
                System.out.println("\n❌ DNI o contraseña incorrectos.");
                if (intentos < MAX_INTENTOS) {
                    System.out.println("Intentos restantes: " + (MAX_INTENTOS - intentos));
                } else {
                    System.out.println("\n❌ Máximo de intentos alcanzado.");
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
        
        System.out.print("DNI: " );
        String dni = scanner.nextLine();

         while(!ValidarDNI(dni)){
           System.out.println("\n❌ El DNI NO es válido, vuelva a intentarlo.");
           System.out.print("DNI: " );
           dni = scanner.nextLine();
        }
    
        
        if (buscarPaciente(dni) != null || buscarMedico(dni) != null) {
            System.out.println("\n❌ El DNI ya está registrado en el sistema.");
            System.out.println("Por favor, use la opción 'Iniciar Sesión'.");
            System.out.println("\nPresione Enter para continuar...");
            scanner.nextLine();
            return;
        }
        
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        
         while(!ValidarTelefono(telefono)){
           System.out.println("\n❌ El teléfono NO es válido, vuelva a intentarlo.");
           System.out.print("Teléfono: " );
           telefono = scanner.nextLine();
        }

        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        while (!ValidarEmail(email)){
            System.out.println("\n❌ El email NO es válido, vuelva a intentarlo.");
           System.out.print("Email: " );
           email = scanner.nextLine();
        }

        
        String contrasena = "";
        boolean contrasenasCoinciden = false;
        
        while (!contrasenasCoinciden) {
            System.out.print("Crear contraseña: ");
            contrasena = scanner.nextLine();
            
            System.out.print("Confirmar contraseña: ");
            String confirmarContrasena = scanner.nextLine();
            
            if (contrasena.equals(confirmarContrasena)) {
                contrasenasCoinciden = true;
            } else {
                System.out.println("\n❌ Las contraseñas no coinciden. Intente nuevamente.\n");
            }
        }

        System.out.println("Registración completada. ¿Desea poder editar algun dato ingresado antes de continuar?\n 1: SI\n 2: NO");
        int resp = scanner.nextInt();
        while (resp != 1  && resp != 2){
          System.out.println("Respuesta incorrecta, ingrese (1/2)");
          resp = scanner.nextInt();
        }
    while (resp == 1){
        System.out.println("¿Que dato desea modificar?\n 1: Nombre\n 2: DNI\n 3: Teléfono\n 4: Email\n 5: Contraseña");
        int resp2 = scanner.nextInt();

        switch (resp2) {
    case 1:
        scanner.nextLine();
        System.out.println("Nombre nuevo:");
        nombre = scanner.nextLine();
       System.out.println("¿Desea volver a modificar otro dato?\n 1: SI\n 2: NO");
        resp = scanner.nextInt();
         while (resp != 1  && resp != 2){
          System.out.println("Respuesta incorrecta, ingrese (1/2)");
          resp = scanner.nextInt();
        }
        break;
    case 2:
    scanner.nextLine();
        System.out.println("DNI nuevo:");
        dni = scanner.nextLine();
        while(!ValidarDNI(dni)){
           System.out.println("❌ El DNI NO es válido, vuelva a intentarlo.");
           System.out.print("DNI: " );
           dni = scanner.nextLine();
        }
     System.out.println("¿Desea volver a modificar otro dato?\n 1: SI\n 2: NO");
        resp = scanner.nextInt();
         while (resp != 1  && resp != 2){
          System.out.println("Respuesta incorrecta, ingrese (1/2)");
          resp = scanner.nextInt();
        }
        break;
    case 3:
    scanner.nextLine();
     System.out.println("Teléfono nuevo:");
        telefono = scanner.nextLine();
         while(!ValidarTelefono(telefono)){
           System.out.println("❌ El teléfono NO es válido, vuelva a intentarlo.");
           System.out.print("Teléfono: " );
           telefono = scanner.nextLine();
        }
         System.out.println("¿Desea volver a modificar otro dato?\n 1: SI\n 2: NO");
        resp = scanner.nextInt();
         while (resp != 1  && resp != 2){
          System.out.println("Respuesta incorrecta, ingrese (1/2)");
          resp = scanner.nextInt();
        }
        break;
    case 4:
    scanner.nextLine();
       System.out.println("Email nuevo:");
       email = scanner.nextLine();
       while (!ValidarEmail(email)){
            System.out.println("❌ El email NO es válido, vuelva a intentarlo.");
           System.out.print("Email: " );
           email = scanner.nextLine();
        }
       System.out.println("¿Desea volver a modificar otro dato?\n 1: SI\n 2: NO");
        resp = scanner.nextInt();
         while (resp != 1  && resp != 2){
          System.out.println("Respuesta incorrecta, ingrese (1/2)");
          resp = scanner.nextInt();
        }
        break;
    case 5:
    scanner.nextLine();
        contrasenasCoinciden = false;
        
        while (!contrasenasCoinciden) {
            System.out.print("Crear contraseña: ");
            contrasena = scanner.nextLine();
            
            System.out.print("Confirmar contraseña: ");
            String confirmarContrasena = scanner.nextLine();
            
            if (contrasena.equals(confirmarContrasena)) {
                contrasenasCoinciden = true;
            } else {
                System.out.println("\n❌ Las contraseñas no coinciden. Intente nuevamente.\n");
            }
        }
      System.out.println("¿Desea volver a modificar otro dato?\n 1: SI\n 2: NO");
        resp = scanner.nextInt();
         while (resp != 1  && resp != 2){
          System.out.println("Respuesta incorrecta, ingrese (1/2)");
          resp = scanner.nextInt();
        }
        break;
  }
}

        scanner.nextLine();
        String historiaClinica = "HC-" + String.format("%03d", pacientes.size() + 1);
        
        Paciente nuevoPaciente = new Paciente(nombre, dni, telefono, email, contrasena, historiaClinica);
        pacientes.add(nuevoPaciente);
        
        System.out.println("\n✓ ¡Registro exitoso!");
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

        if (dni.equals("admin") && contrasena.equals("admin123")) {
            tipoUsuario = "administrador";
            return new Paciente("Administrador", "admin", "555-0000", "admin@sistema.com", "admin123", "ADMIN");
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

    public boolean ValidarDNI(String dni){
    if (dni == null || dni.isEmpty() || dni.length() < 7 || dni.length() > 8){
          return false;
        }
        int max = dni.length();
        int cont = 0;
            while (cont < max) {
                if (!Character.isDigit(dni.charAt(cont))){
               return false;
            }
            cont++;
            }
    return true;
}

public boolean ValidarTelefono(String telefono){
    if (telefono == null || telefono.isEmpty() || telefono.length() < 9 || telefono.length() > 12){
          return false;
        }
        int max = telefono.length();
        int cont = 0;
            while (cont < max) {
                if (!Character.isDigit(telefono.charAt(cont))){
               return false;
            }
            cont++;
            }
    return true;
}

public boolean ValidarEmail(String email){
 if (email.endsWith("@gmail.com") || email.endsWith("@hotmail.com")){
 return true;
} else{
    return false;
}
} 

}