package protocolozero;

// Classe abstrata que define o comportamento comum de cada fase.
public abstract class CamadaSeguranca {

    // Atributos privados para aplicar encapsulamento.
    private String nome;
    private int tentativasRealizadas;

    // Construtor: define o nome da fase e inicia as tentativas em zero.
    public CamadaSeguranca(String nome) {
        this.nome = nome;
        this.tentativasRealizadas = 0;
    }

    // Cada fase apresenta seu próprio enunciado.
    public abstract String getEnunciado();

    // Cada fase verifica sua própria resposta.
    public abstract boolean verificarResposta(String resposta);

    // As subclasses podem definir regras de formato diferentes.
    public boolean formatoValido(String resposta) {
        return resposta.length() > 0;
    }

    // Executa o desafio e permite até três tentativas válidas.
    public boolean executarDesafio(Jogador jogador) {

        for (int tentativa = 1; tentativa <= 3; tentativa++) {

            String resposta = Tela.lerTexto(
                getEnunciado() + "\n\nTentativa " + tentativa + " de 3:"
            );

            // Se o jogador cancelar, a fase é encerrada.
            if (resposta == null) {
                tentativasRealizadas = tentativa - 1;
                return false;
            }

            // Resposta vazia não consome uma tentativa.
            if (resposta.trim().length() == 0) {
                Tela.mensagem("Digite uma resposta!");
                tentativa--;
                continue;
            }

            // Chama a verificação específica da subclasse.
            if (!formatoValido(resposta.trim())) {
                Tela.mensagem("Formato inválido. Confira o enunciado.");
                tentativa--;
                continue;
            }

            if (verificarResposta(resposta.trim())) {

                tentativasRealizadas = tentativa;
                jogador.adicionarPontos(tentativa);
                Tela.mensagem("ACESSO LIBERADO!");
                return true;

            } else {
                Tela.mensagem("RESPOSTA INCORRETA!");
            }
        }

        // Se chegou até aqui, as três tentativas foram utilizadas.
        tentativasRealizadas = 3;
        Tela.mensagem("VOCÊ ESGOTOU SUAS TENTATIVAS!");
        return false;
    }

    // Métodos de acesso aos atributos privados.
    public int getTentativasRealizadas() {
        return tentativasRealizadas;
    }

    public String getNome() {
        return nome;
    }
}
