import java.time.LocalDateTime;

public class Cita {

    private int id;
    private LocalDateTime fechaHora;
    private String motivo;
    private Doctor doctor;
    private Paciente paciente;

    public Cita(int id, LocalDateTime fechaHora, String motivo, Doctor doctor, Paciente paciente) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.doctor = doctor;
        this.paciente = paciente;
    }

    @Override
    public String toString() {
        return "Cita #" + id +
                "\n Fecha y hora: " + fechaHora +
                "\n Doctor: " + doctor.getNombre() +
                "\n Paciente: " + paciente.getNombre() +
                "\n Motivo: " + motivo;
    }
}