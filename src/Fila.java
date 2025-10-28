import java.util.ArrayList;
import java.util.List;

public class Fila {
    private List<Paciente> pacientes;

    public Fila() {
        this.pacientes = new ArrayList<>();
    }

    public void adicionarPaciente(Paciente paciente) {
        pacientes.add(paciente);
        ordenarPorPrioridade();
    }

    public Paciente removerProximo() {
        if (pacientes.isEmpty()) {
            return null;
        }

        Paciente paciente = pacientes.removeFirst();
        paciente.setAtendido(true);
        return paciente;
    }

    public List<Paciente> getPacientes() {
        return new ArrayList<>(pacientes);
    }

    private void ordenarPorPrioridade() {
        pacientes.sort((p1, p2) -> {
            int peso1 = getPesoPrioridade(p1.getPrioridade());
            int peso2 = getPesoPrioridade(p2.getPrioridade());
            return peso1 - peso2;
        });
    }

    private int getPesoPrioridade(String prioridade) {
        switch (prioridade) {
            case Paciente.PRIORIDADE_VERMELHA:
                return 1;
            case Paciente.PRIORIDADE_AMARELA:
                return 2;
            case Paciente.PRIORIDADE_VERDE:
                return 3;
            case Paciente.PRIORIDADE_AZUL:
                return 4;
            default:
                return 5;
        }
    }

    public int getTamanho() {
        return pacientes.size();
    }

    public boolean isEmpty() {
        return pacientes.isEmpty();
    }
}
