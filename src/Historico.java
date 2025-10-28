import java.util.ArrayList;
import java.util.List;

public class Historico {
    private List<Atendimento> atendimentos;

    public Historico() {
        this.atendimentos = new ArrayList<>();
    }

    public void registrarAtendimento(Atendimento atendimento) {
        atendimentos.add(atendimento);
        System.out.println("\nAtendimento registrado no histórico!");
    }

    public void exibirHistorico() {
        if (atendimentos.isEmpty()) {
            System.out.println("\n>>> Nenhum atendimento realizado ainda. <<<\n");
            return;
        }

        System.out.println("\n=== HISTÓRICO DE ATENDIMENTOS ===");
        System.out.println("Total de atendimentos: " + atendimentos.size());
        System.out.println();

        for (int i = 0; i < atendimentos.size(); i++) {
            System.out.println((i + 1) + ". " + atendimentos.get(i));
            System.out.println();
        }
    }

    public List<Atendimento> listarAtendidos() {
        return new ArrayList<>(atendimentos);
    }

    public int getTotal() {
        return atendimentos.size();
    }
}
