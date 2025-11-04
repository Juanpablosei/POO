import java.util.ArrayList;

public class Agenda {
    private ArrayList<Turno> listaTurnos;

    public Agenda() {
        this.listaTurnos = new ArrayList<>();
    }

    public void agregarTurno(Turno turno) {
        listaTurnos.add(turno);
        System.out.println("Turno agregado a la agenda.");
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

