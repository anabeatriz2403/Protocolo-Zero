package protocolozero;

// Guarda o nome e os pontos do jogador durante a partida.
public class Jogador {
    private String nome;
    private int[] pontos;

    public Jogador(String nome, int quantidadeDesafios) {
        this.nome = nome;
        // Cada posição começa com zero pontos.
        pontos = new int[quantidadeDesafios];
    }

    public String getNome() {
        return nome;
    }

    // Guarda os pontos na posição correspondente ao desafio concluído.
    public void adicionarPontos(int indice, int tentativa) {
        if (tentativa == 1) {
            pontos[indice] = 150;
        } else if (tentativa == 2) {
            pontos[indice] = 120;
        } else {
            pontos[indice] = 100;
        }
    }

    public int getPontos(int indice) {
        return pontos[indice];
    }

    // Percorre o vetor e soma os pontos de todos os desafios.
    public int getPontuacao() {
        int total = 0;
        for (int i = 0; i < pontos.length; i++) {
            total += pontos[i];
        }
        return total;
    }
}
