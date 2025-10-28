import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    private static Fila fila;
    private static Historico historico;
    private static Triagem triagem;
    private static List<Medico> medicos;
    private static Scanner scanner;

    static void main(String[] args) {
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
        System.out.println("║         🏥 SISTEMA DE ATENDIMENTO MÉDICO 🏥                  ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Inicializando componentes do sistema...                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        criarMedicos();

        inicializarPacientes();

        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║  ✓ Sistema inicializado com sucesso!                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        pausar();
    }

    private static void criarMedicos() {
        medicos.add(new Medico("Dr. João Silva", "123.456.789-00",
                "CRM-12345", "Clínico Geral"));
        medicos.add(new Medico("Dra. Maria Santos", "987.654.321-00",
                "CRM-54321", "Pediatra"));
        medicos.add(new Medico("Dr. Carlos Oliveira", "456.789.123-00",
                "CRM-67890", "Cardiologista"));

        System.out.println("  ✓ " + medicos.size() + " médicos registrados");
    }

    private static void inicializarPacientes() {
        String[][] dadosPacientes = {
                {"Ana Silva", "123.456.789-01", "Febre alta", Paciente.PRIORIDADE_VERMELHA},
                {"Bruno Costa", "123.456.789-02", "Dor de cabeça", Paciente.PRIORIDADE_VERDE},
                {"Carlos Mendes", "123.456.789-03", "Dor no peito intensa", Paciente.PRIORIDADE_VERMELHA},
                {"Diana Ferreira", "123.456.789-04", "Tosse persistente", Paciente.PRIORIDADE_VERDE},
                {"Eduardo Pereira", "123.456.789-05", "Falta de ar severa e constante", Paciente.PRIORIDADE_VERMELHA},
                {"Fernanda Gomes", "123.456.789-06", "Dor abdominal", Paciente.PRIORIDADE_AMARELA},
                {"Gabriel Rodrigues", "123.456.789-07", "Vertigem", Paciente.PRIORIDADE_AZUL},
                {"Helena Martins", "123.456.789-08", "Inflamação na garganta", Paciente.PRIORIDADE_VERDE},
                {"Igor Santos", "123.456.789-09", "Alergias leves", Paciente.PRIORIDADE_AZUL},
                {"Julia Souza", "123.456.789-10", "Pressão alta crítica", Paciente.PRIORIDADE_AMARELA},
                {"Kevin Alves", "123.456.789-11", "Queda do cabelo", Paciente.PRIORIDADE_AZUL},
                {"Larissa Barbosa", "123.456.789-12", "Enjoo matinal", Paciente.PRIORIDADE_VERDE},
                {"Matheus Correa", "123.456.789-13", "Hemorragia nasal", Paciente.PRIORIDADE_AMARELA},
                {"Nicole Oliveira", "123.456.789-14", "Manchas na pele", Paciente.PRIORIDADE_AZUL},
                {"Oscar Ramos", "123.456.789-15", "Insônia crônica", Paciente.PRIORIDADE_VERDE},
                {"Patricia Dias", "123.456.789-16", "Fadiga extrema", Paciente.PRIORIDADE_AMARELA},
                {"Quentin Rocha", "123.456.789-17", "Dor nas articulações", Paciente.PRIORIDADE_VERDE},
                {"Raquel Campos", "123.456.789-18", "Vômito intenso", Paciente.PRIORIDADE_AMARELA},
                {"Samuel Xavier", "123.456.789-19", "Inchaço nos pés", Paciente.PRIORIDADE_VERDE},
                {"Tania Mota", "123.456.789-20", "Tremores e convulsões", Paciente.PRIORIDADE_VERMELHA}
        };

        for (String[] dados : dadosPacientes) {
            Paciente paciente = new Paciente(dados[0], dados[1], dados[2]);
            paciente.setPrioridade(dados[3]);
            fila.adicionarPaciente(paciente);
        }

        System.out.println("  ✓ 20 pacientes cadastrados na fila de atendimento\n");
    }

    private static void exibirMenuPrincipal() {
        int opcao;

        do {
            limparTela();
            System.out.println("╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║  MENU PRINCIPAL                                                ║");
            System.out.println("╠════════════════════════════════════════════════════════════════╣");
            System.out.println("║                                                                ║");
            System.out.println("║  1 Ver fila de atendimento                                     ║");
            System.out.println("║  2 Adicionar novo paciente                                     ║");
            System.out.println("║  3 Atender próximo da fila                                     ║");
            System.out.println("║  4 Ver histórico de atendimentos                               ║");
            System.out.println("║  5 Ver informações dos médicos                                 ║");
            System.out.println("║  0 Sair do sistema                                             ║");
            System.out.println("║                                                                ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝");
            System.out.print("\n👉 Digite sua opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        fila.mostrarFila();
                        pausar();
                        break;
                    case 2:
                        adicionarNovoPaciente();
                        pausar();
                        break;
                    case 3:
                        simularAtendimento();
                        pausar();
                        break;
                    case 4:
                        historico.exibirHistorico();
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
                        System.out.println("\n❌ Opção inválida! Tente novamente.\n");
                        pausar();
                }
            } catch (NumberFormatException e) {
                System.out.println("\n❌ Entrada inválida! Digite apenas números.\n");
                opcao = -1;
                pausar();
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void adicionarNovoPaciente() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║              ADICIONAR NOVO PACIENTE                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        System.out.print("📝 Nome do paciente: ");
        String nome = scanner.nextLine();

        System.out.print("🆔 CPF do paciente: ");
        String cpf = scanner.nextLine();

        System.out.print("🩺 Sintomas apresentados: ");
        String sintomas = scanner.nextLine();

        Paciente paciente = new Paciente(nome, cpf, sintomas);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                 PERGUNTAS DE TRIAGEM                           ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Responda as perguntas abaixo com S (Sim) ou N (Não):          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        String[] respostas = new String[4];

        System.out.print(triagem.perguntas[0]);
        respostas[0] = scanner.nextLine();

        System.out.print(triagem.perguntas[1]);
        respostas[1] = scanner.nextLine();

        System.out.print(triagem.perguntas[2]);
        respostas[2] = scanner.nextLine();

        System.out.print(triagem.perguntas[3]);
        respostas[3] = scanner.nextLine();

        triagem.realizarTriagem(paciente, respostas);

        fila.adicionarPaciente(paciente);

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║  ✓ Paciente cadastrado e adicionado à fila com sucesso!        ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static void simularAtendimento() {
        if (fila.isEmpty()) {
            System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
            System.out.println("║  ⚠️  FILA VAZIA                                                ║");
            System.out.println("║  Não há pacientes aguardando atendimento no momento.           ║");
            System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║           🩺 INICIANDO ATENDIMENTO                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        Paciente paciente = fila.removerProximo();

        Medico medico = escolherMedico();

        Atendimento atendimento = new Atendimento(paciente, medico);

        historico.registrarAtendimento(atendimento);

        String icone = getIconePrioridade(paciente.getPrioridade());

        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                 ATENDIMENTO REALIZADO                          ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                ║");
        System.out.println("║  👤 Paciente: " + String.format("%-47s", paciente.getNome()) + "  ║");
        System.out.println("║  " + icone + "  Prioridade: " + String.format("%-44s", paciente.getPrioridade()) + "  ║");
        System.out.println("║  🩺 Sintomas: " + String.format("%-47s", truncar(paciente.getSintomas(), 47)) + "  ║");
        System.out.println("║                                                                ║");
        System.out.println("║  👨‍⚕️  Médico: " + String.format("%-49s", medico.getNome()) + "║");
        System.out.println("║  🏥 Especialidade: " + String.format("%-42s", medico.getEspecialidade()) + "  ║");
        System.out.println("║  🕐 Horário: " + String.format("%-48s", atendimento.getHoraAtendimento()) + "  ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static Medico escolherMedico() {
        Random random = new Random();
        int indiceAleatorio = random.nextInt(medicos.size());
        return medicos.get(indiceAleatorio);
    }


    private static void exibirMedicos() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                 MÉDICOS DO SISTEMA                             ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("║  Total de médicos cadastrados: " + String.format("%-31s", medicos.size()) + " ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");

        for (int i = 0; i < medicos.size(); i++) {
            Medico medico = medicos.get(i);
            System.out.println("║                                                                ║");
            System.out.println("║  " + (i + 1) + ". 👨‍⚕️ " + String.format("%-56s", medico.getNome()) + "║");
            System.out.println("║     📋 CRM: " + String.format("%-49s", medico.getCrm()) + "  ║");
            System.out.println("║     🏥 Especialidade: " + String.format("%-39s", medico.getEspecialidade()) + "  ║");
        }

        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static void exibirMensagemSaida() {
        limparTela();
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║                 SISTEMA ENCERRADO                              ║");
        System.out.println("║                                                                ║");
        System.out.println("║     Obrigado por utilizar o Sistema de Atendimento Médico!     ║");
        System.out.println("║                                                                ║");
        System.out.println("║                    Até logo!                                   ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static String getIconePrioridade(String prioridade) {
        return switch (prioridade) {
            case Paciente.PRIORIDADE_VERMELHA -> "🔴";
            case Paciente.PRIORIDADE_AMARELA -> "🟡";
            case Paciente.PRIORIDADE_VERDE -> "🟢";
            case Paciente.PRIORIDADE_AZUL -> "🔵";
            default -> "⚪";
        };
    }

    private static String truncar(String texto, int tamanho) {
        if (texto.length() > tamanho) {
            return texto.substring(0, tamanho - 2) + "..";
        }
        return texto;
    }

    private static void pausar() {
        System.out.print("\n Pressione ENTER para continuar...");
        scanner.nextLine();
    }

    private static void limparTela() {
        for (int i = 0; i < 2; i++) {
            System.out.println();
        }
    }


}
