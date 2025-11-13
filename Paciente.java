public class Paciente extends Persona {
    private String historiaClinica;

    public Paciente(String nombre, String dni, String telefono, String email, String contrasena, String historiaClinica) {
        super(nombre, dni, telefono, email, contrasena);
        this.historiaClinica = historiaClinica;
    }

    public String getHistoriaClinica() {
        return historiaClinica;
    }

    public void setHistoriaClinica(String historiaClinica) {
        this.historiaClinica = historiaClinica;
    }

    public boolean solicitarTurno(Agenda agenda, Medico medico, String fecha, String hora) {
        Turno nuevoTurno = new Turno(fecha, hora, this, medico);
        boolean agregado = agenda.agregarTurno(nuevoTurno);
        if (agregado) {
            System.out.println("Turno solicitado exitosamente.");
        }
        return agregado;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("=== DATOS DEL PACIENTE ===");
        super.mostrarDatos();
        System.out.println("Historia Clínica: " + historiaClinica);
        System.out.println("=========================");
    }
}

