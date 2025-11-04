import java.util.ArrayList;

public class Medico extends Persona {
    private String especialidad;
    private String matricula;

    public Medico(String nombre, String dni, String telefono, String email, String contrasena, String especialidad, String matricula) {
        super(nombre, dni, telefono, email, contrasena);
        this.especialidad = especialidad;
        this.matricula = matricula;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void verTurnosAsignados(Agenda agenda) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     TURNOS ASIGNADOS AL DR/DRA.       ║");
        System.out.println("║     " + String.format("%-35s", getNombre()) + "║");
        System.out.println("╚════════════════════════════════════════╝");
        
        ArrayList<Turno> turnos = agenda.buscarTurnosPorMedico(this);
        
        if (turnos.isEmpty()) {
            System.out.println("\n📅 No tiene turnos asignados en este momento.");
            System.out.println("\nℹ️  Los pacientes pueden solicitar turnos con usted.");
            System.out.println("   Cuando lo hagan, aparecerán aquí.");
        } else {
            System.out.println("\n📋 Total de turnos: " + turnos.size());
            for (Turno turno : turnos) {
                turno.mostrarDatos();
            }
        }
        System.out.println("\n" + "=".repeat(44));
    }

    @Override
    public void mostrarDatos() {
        System.out.println("=== DATOS DEL MÉDICO ===");
        super.mostrarDatos();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Matrícula: " + matricula);
        System.out.println("=======================");
    }
}

