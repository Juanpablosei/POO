public class Turno {
    private String fecha;
    private String hora;
    private String estado;
    private Paciente paciente;
    private Medico medico;

    public Turno(String fecha, String hora, Paciente paciente, Medico medico) {
        this.fecha = fecha;
        this.hora = hora;
        this.estado = "ACTIVO";
        this.paciente = paciente;
        this.medico = medico;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public void asignarTurno() {
        this.estado = "ACTIVO";
        System.out.println("Turno asignado correctamente.");
    }

    public void cancelarTurno() {
        this.estado = "CANCELADO";
        System.out.println("Turno cancelado correctamente.");
    }

    public void mostrarDatos() {
        System.out.println("\n--- Turno ---");
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Estado: " + estado);
        System.out.println("Paciente: " + paciente.getNombre());
        System.out.println("Médico: " + medico.getNombre() + " - " + medico.getEspecialidad());
        System.out.println("-------------");
    }
}

