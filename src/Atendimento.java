import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Atendimento {
    private Paciente paciente;
    private Medico medico;
    private String horaAtendimento;

    public Atendimento(Paciente paciente, Medico medico) {
        this.paciente = paciente;
        this.medico = medico;
        this.horaAtendimento = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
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

    public String getHoraAtendimento() {
        return horaAtendimento;
    }

    public void setHoraAtendimento(String horaAtendimento) {
        this.horaAtendimento = horaAtendimento;
    }

    @Override
    public String toString() {
        return "Atendimento em " + horaAtendimento + "\n" +
                "  Paciente: " + paciente.getNome() + " (Prioridade: " +
                paciente.getPrioridade() + ")\n" +
                "  Médico: " + medico.toString();
    }
}
