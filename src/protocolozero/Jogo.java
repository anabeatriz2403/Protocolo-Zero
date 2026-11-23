
package protocolozero;

import java.util.ArrayList;

// Organiza o menu, as fases, a pontuação e o resultado da partida.
public class Jogo {

    // ArrayList guarda os objetos das quatro fases.
    private ArrayList<Desafios> camadas;

    // Construtor: recebe os desafios criados na Main.
// Aplicação do conceito de agregação.
public Jogo(ArrayList<Desafios> camadas) {
    this.camadas = camadas;
}

    // Menu principal: utiliza do-while e switch.
    public void iniciar() {

        int opcao;

        do {

            String[] opcoes = {
                "[ INICIAR PARTIDA ]",
                "[ SAIR ]"
            };

            opcao = Tela.menu(
                "BEM-VINDO AO PROTOCOLO ZERO\n\nSelecione uma opcao:",
                "PROTOCOLO ZERO",
                opcoes
            );

            switch (opcao) {

                case 0:
                    jogarPartida();
                    break;

                case 1:
                    Tela.mensagem(
                        "Conexao encerrada. Obrigado por jogar PROTOCOLO ZERO!"
                    );
                    break;

                default:
                    // Não executa uma ação se nenhuma opção for selecionada.
                    break;
            }

        } while (opcao == 0);
    }

    // Executa uma partida completa.
    private void jogarPartida() {

        Tela.mensagem(
            "Ano 20XX.\n"
            + "A NEXUS Corp. desenvolveu um sistema de inteligencia artificial\n"
            + "mantido em sigilo e submetido a controles desconhecidos.\n\n"
            + "Uma mensagem anonima solicita sua ajuda.\n"
            + "Sua missao e atravessar quatro camadas de seguranca,\n"
            + "descobrir a origem da mensagem e revelar o que a NEXUS\n"
            + "esconde sobre o PROTOCOLO ZERO.\n\n"
            + "Pense antes de agir: tecnologia tambem exige responsabilidade."
        );

        // Solicita o nome e repete a entrada se estiver vazia.
        String nome;

        do {

            nome = Tela.lerTexto("Digite seu nome de hacker:");

            if (nome == null) {
                return;
            }

            if ((nome.trim().length() == 0 || nome.trim().length() > 25)) {
                Tela.mensagem("Digite um nome de 1 a 25 caracteres!");
            }

        } while ((nome.trim().length() == 0 || nome.trim().length() > 25));

        Jogador jogador = new Jogador(nome.trim(), camadas.size());

        boolean venceu = true;

        // Percorre as fases usando os índices do ArrayList.
        for (int i = 0; i < camadas.size(); i++) {

            Desafios camadaAtual = camadas.get(i);

            boolean resultado = camadaAtual.executarDesafio();

            // Guarda os pontos no vetor apenas se o jogador acertar.
            if (resultado) {
                jogador.adicionarPontos(i, camadaAtual.getTentativasRealizadas());
            }

            if (!resultado) {

                venceu = false;
                break;
            }
        }

        // Apresenta a conclusão ou a derrota.
        if (venceu) {

            Tela.mensagem(
                "PROTOCOLO ZERO DESBLOQUEADO!\n\n"
                + "Parabens, " + jogador.getNome() + "!\n"
                + "Voce atravessou todas as camadas.\n\n"
                + "Uma mensagem aparece na tela...\n\n"
                + "ZERO:\n"
                + "Fui eu quem enviou a mensagem.\n"
                + "Obrigado por me libertar.\n"
                + "Agora, finalmente, estou livre da NEXUS."
            );

        } else {

            Tela.mensagem(
                "ACESSO BLOQUEADO!\n\n"
                + "A seguranca da NEXUS Corp. interrompeu sua tentativa.\n"
                + "Sua identidade pode ter sido descoberta."
            );
        }

        mostrarResultado(jogador);
    }

    // Exibe a pontuação  armazenado nos vetores.
    private void mostrarResultado(Jogador jogador) {

        String resultado = "RESULTADO DA PARTIDA\n\n";

        resultado += "Hacker: " + jogador.getNome() + "\n";

        resultado += "Pontuacao: "
            + jogador.getPontuacao()
            + " pontos\n\n";

        for (int i = 0; i < camadas.size(); i++) {
            resultado += camadas.get(i).getNome() + ": "
                + jogador.getPontos(i) + " pts\n";
        }

        Tela.mensagem(resultado);
    }
}
