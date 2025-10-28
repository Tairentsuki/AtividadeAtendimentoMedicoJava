import java.util.ArrayList;
import java.util.List;

public class Historico {
    private List<Atendimento> atendimentos;

    public Historico() {
        this.atendimentos = new ArrayList<>();
    }

    public void registrarAtendimento(Atendimento atendimento) {
        atendimentos.add(atendimento);
    }

    public List<Atendimento> getAtendimentos() {
        return new ArrayList<>(atendimentos);
    }

    public int getTotal() {
        return atendimentos.size();
    }

    public boolean isEmpty() {
        return atendimentos.isEmpty();
    }
}
