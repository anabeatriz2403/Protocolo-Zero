package protocolozero;

// Classe abstrata que define o comportamento comum das fases.
public abstract class Desafios {

    // Atributos privados para aplicar encapsulamento.
    private String nome;
    private int tentativasRealizadas;

    // Construtor da classe.
    public Desafios(String nome) {
        this.nome = nome;
        this.tentativasRealizadas = 0;
    }

    // Métodos abstratos implementados pelas subclasses.
    public abstract String getEnunciado();

    public abstract boolean verificarResposta(String resposta);

    // Executa o desafio com até três tentativas.
    public boolean executarDesafio() {

        for (int tentativa = 1; tentativa <= 3; tentativa++) {

            // Solicita a resposta do jogador.
            String resposta = Tela.lerTexto(
                getEnunciado() + "\n\nTentativa " + tentativa + " de 3:"
            );

            // Encerra a fase caso o jogador cancele.
            if (resposta == null) {
                tentativasRealizadas = tentativa - 1;
                return false;
            }

            // Registra a tentativa realizada.
            tentativasRealizadas = tentativa;

            // Verifica a resposta utilizando polimorfismo.
            if (verificarResposta(resposta.trim())) {

                Tela.mensagem("ACESSO LIBERADO!");
                return true;

            } else {

                Tela.mensagem("RESPOSTA INCORRETA!");
            }
        }

        // Encerra o desafio após três erros.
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