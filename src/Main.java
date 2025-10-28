import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Fila fila;
    private static Historico historico;
    private static Triagem triagem;
    private static List<Medico> medicos;
    private static Scanner scanner;

    public static void main(String[] args) {

        inicializarSistema();
        exibirMenuPrincipal();
    }

    private static void inicializarSistema() {
        fila = new Fila();
        historico = new Historico();
        triagem = new Triagem();
        medicos = new ArrayList<>();
        scanner = new Scanner(System.in);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║         SISTEMA DE ATENDIMENTO MEDICO                          ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Inicializando componentes do sistema...                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        criarMedicos();

        inicializarPacientes();

        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║  [OK] Sistema inicializado com sucesso!                        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        pausar();
    }

    private static void criarMedicos() {
        medicos.add(new Medico("Dr. Joao Silva", "123.456.789-00",
                "CRM-12345", "Clinico Geral"));
        medicos.add(new Medico("Dra. Maria Santos", "987.654.321-00",
                "CRM-54321", "Pediatra"));
        medicos.add(new Medico("Dr. Carlos Oliveira", "456.789.123-00",
                "CRM-67890", "Cardiologista"));

        System.out.println("  [OK] " + medicos.size() + " medicos registrados");
    }

    private static void inicializarPacientes() {
        String[][] dadosPacientes = {
                {"Ana Silva", "123.456.789-01", "Febre alta", Paciente.PRIORIDADE_VERMELHA},
                {"Bruno Costa", "123.456.789-02", "Dor de cabeca", Paciente.PRIORIDADE_VERDE},
                {"Carlos Mendes", "123.456.789-03", "Dor no peito intensa", Paciente.PRIORIDADE_VERMELHA},
                {"Diana Ferreira", "123.456.789-04", "Tosse persistente", Paciente.PRIORIDADE_VERDE},
                {"Eduardo Pereira", "123.456.789-05", "Falta de ar severa", Paciente.PRIORIDADE_VERMELHA},
                {"Fernanda Gomes", "123.456.789-06", "Dor abdominal", Paciente.PRIORIDADE_AMARELA},
                {"Gabriel Rodrigues", "123.456.789-07", "Vertigem", Paciente.PRIORIDADE_AZUL},
                {"Helena Martins", "123.456.789-08", "Inflamacao na garganta", Paciente.PRIORIDADE_VERDE},
                {"Igor Santos", "123.456.789-09", "Alergias leves", Paciente.PRIORIDADE_AZUL},
                {"Julia Souza", "123.456.789-10", "Pressao alta critica", Paciente.PRIORIDADE_AMARELA},
                {"Kevin Alves", "123.456.789-11", "Queda do cabelo", Paciente.PRIORIDADE_AZUL},
                {"Larissa Barbosa", "123.456.789-12", "Enjoo matinal", Paciente.PRIORIDADE_VERDE},
                {"Matheus Correa", "123.456.789-13", "Hemorragia nasal", Paciente.PRIORIDADE_AMARELA},
                {"Nicole Oliveira", "123.456.789-14", "Manchas na pele", Paciente.PRIORIDADE_AZUL},
                {"Oscar Ramos", "123.456.789-15", "Insonia cronica", Paciente.PRIORIDADE_VERDE},
                {"Patricia Dias", "123.456.789-16", "Fadiga extrema", Paciente.PRIORIDADE_AMARELA},
                {"Quentin Rocha", "123.456.789-17", "Dor nas articulacoes", Paciente.PRIORIDADE_VERDE},
                {"Raquel Campos", "123.456.789-18", "Vomito intenso", Paciente.PRIORIDADE_AMARELA},
                {"Samuel Xavier", "123.456.789-19", "Inchaço nos pes", Paciente.PRIORIDADE_VERDE},
                {"Tania Mota", "123.456.789-20", "Tremores e convulsoes", Paciente.PRIORIDADE_VERMELHA}
        };

        // Criar e adicionar pacientes à fila
        for (String[] dados : dadosPacientes) {
            Paciente paciente = new Paciente(dados[0], dados[1], dados[2]);
            paciente.setPrioridade(dados[3]);
            fila.adicionarPaciente(paciente);
        }

        System.out.println("  [OK] 20 pacientes cadastrados na fila de atendimento\n");
    }

    private static void exibirMenuPrincipal() {
        int opcao;

        do {
            limparTela();
            System.out.println("╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║              MENU PRINCIPAL                                    ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║                                                                ║");
            System.out.println("║  1 - Ver fila de atendimento                                   ║");
            System.out.println("║  2 - Adicionar novo paciente                                   ║");
            System.out.println("║  3 - Atender próximo paciente                                  ║");
            System.out.println("║  4 - Ver historico de atendimentos                             ║");
            System.out.println("║  5 - Ver informacoes dos medicos                               ║");
            System.out.println("║  0 - Sair do sistema                                           ║");
            System.out.println("║                                                                ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");
            System.out.print("\n> Digite sua opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        exibirFila();
                        pausar();
                        break;
                    case 2:
                        adicionarNovoPaciente();
                        pausar();
                        break;
                    case 3:
                        AtenderProximo();
                        pausar();
                        break;
                    case 4:
                        exibirHistorico();
                        pausar();
                        break;
                    case 5:
                        exibirMedicos();
                        pausar();
                        break;
                    case 0:
                        exibirMensagemSaida();
                        break;
                    default:
                        System.out.println("\n[ERRO] Opcao invalida! Tente novamente.\n");
                        pausar();
                }
            } catch (NumberFormatException e) {
                System.out.println("\n[ERRO] Entrada invalida! Digite apenas numeros.\n");
                opcao = -1;
                pausar();
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirFila() {
        if (fila.isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║        FILA VAZIA                          ║");
            System.out.println("╚════════════════════════════════════════════╝\n");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                          FILA DE ATENDIMENTO MEDICO                                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Posicao │ Nome                    │ Prioridade │ Sintomas                 │ CPF        ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");

        List<Paciente> pacientes = fila.getPacientes();
        for (int i = 0; i < pacientes.size(); i++) {
            Paciente p = pacientes.get(i);

            String posicao = String.format("%2d", i + 1);
            String nome = truncarTexto(p.getNome(), 22);
            String prioridade = p.getPrioridade();
            String sintomas = truncarTexto(p.getSintomas(), 23);
            String cpf = p.getCpf();

            System.out.printf("║  %s   │ %-22s │ %-10s │ %-23s │ %-8s ║\n",
                    posicao, nome, prioridade, sintomas, cpf);
        }

        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Total de pacientes aguardando: " + String.format("%-55s", fila.getTamanho()) + " ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════╝\n");
    }

    private static void adicionarNovoPaciente() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║           ADICIONAR NOVO PACIENTE                              ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        System.out.print("Nome do paciente: ");
        String nome = scanner.nextLine();

        System.out.print("CPF do paciente: ");
        String cpf = scanner.nextLine();

        System.out.print("Sintomas apresentados: ");
        String sintomas = scanner.nextLine();

        Paciente paciente = new Paciente(nome, cpf, sintomas);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              PERGUNTAS DE TRIAGEM                              ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Responda as perguntas abaixo com S (Sim) ou N (Nao):          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        String[] perguntas = triagem.getPerguntas();
        String[] respostas = new String[perguntas.length];

        for (int i = 0; i < perguntas.length; i++) {
            System.out.print(perguntas[i]);
            respostas[i] = scanner.nextLine();
        }

        String prioridade = triagem.realizarTriagem(respostas);
        int pontuacao = triagem.calcularPontuacao(respostas);

        paciente.setPrioridade(prioridade);

        String descricao = getDescricaoPrioridade(prioridade);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              TRIAGEM CONCLUIDA                                 ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                ║");
        System.out.println("║      Prioridade: " + String.format("%-46s", prioridade) + "    ║");
        System.out.println("║     " + String.format("%-57s", descricao) + "║");
        System.out.println("║     Pontuacao: " + String.format("%-44s", pontuacao + "/11 pontos") + "║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        fila.adicionarPaciente(paciente);

        System.out.println("[OK] Paciente " + paciente.getNome() + " adicionado a fila com prioridade " + prioridade);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║  [OK] Paciente cadastrado e adicionado a fila com sucesso!    ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static void AtenderProximo() {
        if (fila.isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║  [AVISO] FILA VAZIA                                           ║");
            System.out.println("║  Nao ha pacientes aguardando atendimento no momento.           ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║           INICIANDO ATENDIMENTO                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        Paciente paciente = fila.removerProximo();

        Medico medico = escolherMedicoAleatorio();

        Atendimento atendimento = new Atendimento(paciente, medico);

        historico.registrarAtendimento(atendimento);


        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              ATENDIMENTO REALIZADO                             ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                ║");
        System.out.println("║  Paciente: " + String.format("%-47s", paciente.getNome()) + "   ║");
        System.out.println("║  Prioridade: " + String.format("%-44s", paciente.getPrioridade()) + "   ║");
        System.out.println("║  Sintomas: " + String.format("%-47s", truncar(paciente.getSintomas(), 47)) + "║");
        System.out.println("║                                                                ║");
        System.out.println("║  Medico: " + String.format("%-49s", medico.getNome()) + "║");
        System.out.println("║  Especialidade: " + String.format("%-42s", medico.getEspecialidade()) + "║");
        System.out.println("║  Horario: " + String.format("%-48s", atendimento.getHoraAtendimento()) + "║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static void exibirHistorico() {
        if (historico.isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════╗");
            System.out.println("║   NENHUM ATENDIMENTO REALIZADO AINDA       ║");
            System.out.println("╚════════════════════════════════════════════╝\n");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                          HISTORICO DE ATENDIMENTOS                                     ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ # │ Paciente              │ Prioridade │ Medico               │ Data/Hora              ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");

        List<Atendimento> atendimentos = historico.getAtendimentos();
        for (int i = 0; i < atendimentos.size(); i++) {
            Atendimento at = atendimentos.get(i);
            Paciente p = at.getPaciente();
            Medico m = at.getMedico();

            String numero = String.format("%2d", i + 1);
            String nomePaciente = truncarTexto(p.getNome(), 20);
            String prioridade = p.getPrioridade();
            String nomeMedico = truncarTexto(m.getNome(), 20);
            String horario = at.getHoraAtendimento();

            System.out.printf("║ %s │ %-20s │ %-10s │ %-20s │ %-19s ║\n",
                    numero, nomePaciente, prioridade, nomeMedico, horario);
        }

        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ Total de atendimentos realizados: " + String.format("%-50s", historico.getTotal()) + " ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════╝\n");
    }

    private static void exibirMedicos() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              MEDICOS DO SISTEMA                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Total de medicos cadastrados: " + String.format("%-31s", medicos.size()) + "║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");

        for (int i = 0; i < medicos.size(); i++) {
            Medico medico = medicos.get(i);
            System.out.println("║                                                                ║");
            System.out.println("║  " + (i + 1) + ". " + String.format("%-56s", medico.getNome()) + "║");
            System.out.println("║     CRM: " + String.format("%-51s", medico.getCrm()) + "║");
            System.out.println("║     Especialidade: " + String.format("%-42s", medico.getEspecialidade()) + "║");
        }

        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static void exibirMensagemSaida() {
        limparTela();
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║              SISTEMA ENCERRADO                                 ║");
        System.out.println("║                                                                ║");
        System.out.println("║     Obrigado por utilizar o Sistema de Atendimento Medico!     ║");
        System.out.println("║                                                                ║");
        System.out.println("║                    Ate logo!                                   ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static Medico escolherMedicoAleatorio() {
        int indiceAleatorio = (int) (Math.random() * medicos.size());
        return medicos.get(indiceAleatorio);
    }

    private static String getDescricaoPrioridade(String prioridade) {
        switch (prioridade) {
            case Paciente.PRIORIDADE_VERMELHA:
                return "EMERGENCIA - Atendimento imediato";
            case Paciente.PRIORIDADE_AMARELA:
                return "URGENTE - Atendimento prioritario";
            case Paciente.PRIORIDADE_VERDE:
                return "POUCO URGENTE - Pode aguardar";
            case Paciente.PRIORIDADE_AZUL:
                return "NAO URGENTE - Atendimento eletivo";
            default:
                return "Prioridade desconhecida";
        }
    }

    private static String truncarTexto(String texto, int tamanho) {
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho - 2) + "..";
        }
        return String.format("%-" + tamanho + "s", texto);
    }

    private static String truncar(String texto, int tamanho) {
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho - 2) + "..";
        }
        return texto;
    }

    private static void pausar() {
        System.out.print("\n> Pressione ENTER para continuar...");
        scanner.nextLine();
    }

    private static void limparTela() {
        for (int i = 0; i < 2; i++) {
            System.out.println();
        }
    }
}
