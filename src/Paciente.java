public class Paciente extends Pessoa {
    public static final String PRIORIDADE_VERMELHA = "VERMELHA";
    public static final String PRIORIDADE_AMARELA = "AMARELA";
    public static final String PRIORIDADE_VERDE = "VERDE";
    public static final String PRIORIDADE_AZUL = "AZUL";

    private String prioridade;
    private String sintomas;
    private boolean atendido;

    public Paciente(String nome, String cpf, String sintomas) {
        super(nome, cpf);
        this.sintomas = sintomas;
        this.atendido = false;
        this.prioridade = null; // Será definido pela triagem
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void setAtendido(boolean atendido) {
        this.atendido = atendido;
    }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ") - Prioridade: " + prioridade +
                " - Sintomas: " + sintomas;
    }
}
