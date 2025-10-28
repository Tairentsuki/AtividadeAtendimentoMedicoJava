public class Triagem {

    private String[] perguntas = {
            "1  Está com falta de ar ou dificuldade para respirar? [S/N]: ",
            "2  Está sentindo dor no peito? [S/N]: ",
            "3  Está com sangramento ativo ou vômito intenso? [S/N]: ",
            "4  Os sintomas começaram há menos de 1 hora? [S/N]: "
    };

    private int[] pesos = {3, 3, 3, 2};

    public String realizarTriagem(String[] respostas) {
        int pontuacao = calcularPontuacao(respostas);

        if (pontuacao >= 8) {
            return Paciente.PRIORIDADE_VERMELHA;
        } else if (pontuacao >= 5) {
            return Paciente.PRIORIDADE_AMARELA;
        } else if (pontuacao >= 2) {
            return Paciente.PRIORIDADE_VERDE;
        } else {
            return Paciente.PRIORIDADE_AZUL;
        }
    }

    public int calcularPontuacao(String[] respostas) {
        int pontuacao = 0;

        for (int i = 0; i < respostas.length; i++) {
            if (respostas[i].equalsIgnoreCase("S")) {
                pontuacao += pesos[i];
            }
        }

        return pontuacao;
    }

    public String[] getPerguntas() {
        return perguntas;
    }

    public int[] getPesos() {
        return pesos;
    }
}
