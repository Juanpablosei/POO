import java.util.ArrayList;

public class Agenda {
    private ArrayList<Turno> listaTurnos;

    public Agenda() {
        this.listaTurnos = new ArrayList<>();
    }

    public boolean agregarTurno(Turno turno) {
        // Validar que el médico no tenga otro turno activo en la misma fecha y hora
        if (existeTurnoMedico(turno.getMedico().getDni(), turno.getFecha(), turno.getHora())) {
            System.out.println("ERROR: El médico ya tiene un turno activo en esa fecha y hora.");
            return false;
        }
        
        // Validar que el paciente no tenga otro turno activo en la misma fecha y hora
        if (existeTurnoPaciente(turno.getPaciente().getDni(), turno.getFecha(), turno.getHora())) {
            System.out.println("ERROR: Ya tiene un turno activo en esa fecha y hora.");
            return false;
        }
        
        listaTurnos.add(turno);
        System.out.println("Turno agregado a la agenda.");
        return true;
    }
    
    private boolean existeTurnoMedico(String dniMedico, String fecha, String hora) {
        for (Turno turno : listaTurnos) {
            if (turno.getMedico().getDni().equals(dniMedico) &&
                turno.getFecha().equals(fecha) &&
                turno.getHora().equals(hora) &&
                turno.getEstado().equals("ACTIVO")) {
                return true;
            }
        }
        return false;
    }
    
    private boolean existeTurnoPaciente(String dniPaciente, String fecha, String hora) {
        for (Turno turno : listaTurnos) {
            if (turno.getPaciente().getDni().equals(dniPaciente) &&
                turno.getFecha().equals(fecha) &&
                turno.getHora().equals(hora) &&
                turno.getEstado().equals("ACTIVO")) {
                return true;
            }
        }
        return false;
    }

    public Turno buscarTurno(String pacienteDni, String fecha) {
        for (Turno turno : listaTurnos) {
            if (turno.getPaciente().getDni().equals(pacienteDni) && 
                turno.getFecha().equals(fecha) && 
                turno.getEstado().equals("ACTIVO")) {
                return turno;
            }
        }
        return null;
    }

    public ArrayList<Turno> buscarTurnosPorMedico(Medico medico) {
        ArrayList<Turno> turnosDelMedico = new ArrayList<>();
        for (Turno turno : listaTurnos) {
            if (turno.getMedico().getDni().equals(medico.getDni()) && 
                turno.getEstado().equals("ACTIVO")) {
                turnosDelMedico.add(turno);
            }
        }
        return turnosDelMedico;
    }

    public void mostrarTurnos() {
        System.out.println("\n======= LISTA DE TURNOS =======");
        if (listaTurnos.isEmpty()) {
            System.out.println("No hay turnos registrados.");
        } else {
            for (Turno turno : listaTurnos) {
                turno.mostrarDatos();
            }
        }
        System.out.println("===============================\n");
    }

    public void mostrarTurnosActivos() {
        System.out.println("\n===== TURNOS ACTIVOS =====");
        boolean hayActivos = false;
        for (Turno turno : listaTurnos) {
            if (turno.getEstado().equals("ACTIVO")) {
                turno.mostrarDatos();
                hayActivos = true;
            }
        }
        if (!hayActivos) {
            System.out.println("No hay turnos activos.");
        }
        System.out.println("==========================\n");
    }

    public ArrayList<Turno> getListaTurnos() {
        return listaTurnos;
    }
}

