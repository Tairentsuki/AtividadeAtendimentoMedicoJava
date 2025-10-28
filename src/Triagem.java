public class Triagem {
    String[] perguntas = {"1 Está com falta de ar ou dificuldade para respirar? [S/N]: ", "2 Está sentindo dor no peito? [S/N]: ", "3 Está com sangramento ativo ou vômito intenso? [S/N]: ", "4 Os sintomas começaram há menos de 1 hora? [S/N]: "};

    public void realizarTriagem(Paciente paciente, String[] respostas) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              🩺 TRIAGEM DE CLASSIFICAÇÃO                      ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Paciente: " + String.format("%-50s", paciente.getNome()) + "║");
        System.out.println("║  Sintomas: " + String.format("%-50s", truncar(paciente.getSintomas(), 50)) + "║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        int pontuacao = 0;

        if (respostas[0].equalsIgnoreCase("S")) pontuacao += 3;
        if (respostas[1].equalsIgnoreCase("S")) pontuacao += 3;
        if (respostas[2].equalsIgnoreCase("S")) pontuacao += 3;
        if (respostas[3].equalsIgnoreCase("S")) pontuacao += 2;

        // Determinar prioridade baseada na pontuação
        String prioridade;
        String icone;
        String descricao;

        if (pontuacao >= 8) {
            prioridade = Paciente.PRIORIDADE_VERMELHA;
            icone = "🔴";
            descricao = "EMERGÊNCIA - Atendimento imediato";
        } else if (pontuacao >= 5) {
            prioridade = Paciente.PRIORIDADE_AMARELA;
            icone = "🟡";
            descricao = "URGENTE - Atendimento prioritário";
        } else if (pontuacao >= 2) {
            prioridade = Paciente.PRIORIDADE_VERDE;
            icone = "🟢";
            descricao = "POUCO URGENTE - Pode aguardar";
        } else {
            prioridade = Paciente.PRIORIDADE_AZUL;
            icone = "🔵";
            descricao = "NÃO URGENTE";
        }

        paciente.setPrioridade(prioridade);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              ✅ TRIAGEM CONCLUÍDA                             ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                ║");
        System.out.println("║  " + icone + "  Prioridade: " + String.format("%-46s", prioridade) + "║");
        System.out.println("║  📊 " + String.format("%-59s", descricao) + "║");
        System.out.println("║  🎯 Pontuação: " + String.format("%-46s", pontuacao + "/11 pontos") + "║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private String truncar(String texto, int tamanho) {
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho - 2) + "..";
        }
        return texto;
    }
}
