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
        System.out.println("✓ Paciente " + paciente.getNome() +
                " adicionado à fila com prioridade " +
                paciente.getPrioridade());
    }

    public Paciente removerProximo() {
        if (pacientes.isEmpty()) {
            System.out.println("Fila vazia! Não há pacientes para atender.");
            return null;
        }

        Paciente paciente = pacientes.removeFirst();
        paciente.setAtendido(true);
        return paciente;
    }

    public void mostrarFila() {
        if (pacientes.isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║        FILA VAZIA                          ║");
            System.out.println("╚════════════════════════════════════════════╝\n");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                          FILA DE ATENDIMENTO MÉDICO                                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Posição │ Nome                    │ Prioridade │ Sintomas                 │ CPF        ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");

        for (int i = 0; i < pacientes.size(); i++) {
            Paciente p = pacientes.get(i);
            String icone = getIconePrioridade(p.getPrioridade());

            String posicao = String.format("%2d", i + 1);
            String nome = truncarTexto(p.getNome(), 22);
            String prioridade = icone + " " + p.getPrioridade();
            String sintomas = truncarTexto(p.getSintomas(), 23);
            String cpf = p.getCpf();

            System.out.printf("║   %s   │ %-22s │ %-10s │ %-23s │ %-8s ║\n",
                    posicao, nome, prioridade, sintomas, cpf);
        }

        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Total de pacientes aguardando: " + String.format("%-55s", pacientes.size()) + "║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════╝\n");
    }

    private String getIconePrioridade(String prioridade) {
        return switch (prioridade) {
            case Paciente.PRIORIDADE_VERMELHA -> "🔴";
            case Paciente.PRIORIDADE_AMARELA -> "🟡";
            case Paciente.PRIORIDADE_VERDE -> "🟢";
            case Paciente.PRIORIDADE_AZUL -> "🔵";
            default -> "⚪";
        };
    }

    private String truncarTexto(String texto, int comprimento) {
        if (texto.length() > comprimento) {
            return texto.substring(0, comprimento - 2) + "..";
        }
        return String.format("%-" + comprimento + "s", texto);
    }

    private void ordenarPorPrioridade() {
        pacientes.sort((p1, p2) -> {
            int peso1 = getPesoPrioridade(p1.getPrioridade());
            int peso2 = getPesoPrioridade(p2.getPrioridade());
            return peso1 - peso2;
        });
    }

    private int getPesoPrioridade(String prioridade) {
        return switch (prioridade) {
            case Paciente.PRIORIDADE_VERMELHA -> 1;
            case Paciente.PRIORIDADE_AMARELA -> 2;
            case Paciente.PRIORIDADE_VERDE -> 3;
            case Paciente.PRIORIDADE_AZUL -> 4;
            default -> 5;
        };
    }

    public int getTamanho() {
        return pacientes.size();
    }

    public boolean isEmpty() {
        return pacientes.isEmpty();
    }
}
