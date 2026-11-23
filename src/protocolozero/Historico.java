package protocolozero;

// Guarda em vetores os resultados das fases de uma partida.
public class Historico {

    // Cada posição dos vetores representa uma fase.
    private String[] nomesCamadas;
    private int[] tentativasPorCamada;
    private boolean[] fasesConcluidas;
    private int[] pontosPorCamada;

    // Indica quantas fases já foram registradas.
    private int quantidadeRegistrada;

    // Cria os vetores com o tamanho informado.
    public Historico(int quantidadeCamadas) {
        nomesCamadas = new String[quantidadeCamadas];
        tentativasPorCamada = new int[quantidadeCamadas];
        fasesConcluidas = new boolean[quantidadeCamadas];
        pontosPorCamada = new int[quantidadeCamadas];
        quantidadeRegistrada = 0;
    }

    // Registra o resultado de uma fase na próxima posição livre.
    public void registrarResultado(String nome, int tentativas, boolean concluiu, int pontos) {

        // Evita tentar guardar dados além do tamanho dos vetores.
        if (quantidadeRegistrada < nomesCamadas.length) {
            nomesCamadas[quantidadeRegistrada] = nome;
            tentativasPorCamada[quantidadeRegistrada] = tentativas;
            fasesConcluidas[quantidadeRegistrada] = concluiu;
            pontosPorCamada[quantidadeRegistrada] = pontos;
            quantidadeRegistrada++;
        }
    }

    // Monta um relatório usando for-each para percorrer os nomes.
    public String gerarRelatorio() {

        String relatorio = "FASE | STATUS | TENTATIVAS | PONTOS\n\n";
        int indice = 0;

        for (String nome : nomesCamadas) {

            // Só mostra posições que já receberam um resultado.
            if (indice < quantidadeRegistrada) {

                relatorio += nome + ": ";
                if (fasesConcluidas[indice]) {
                    relatorio += "OK";
                } else {
                    relatorio += "Falha";
                }
                relatorio += " | " + tentativasPorCamada[indice]
                    + "/3 | " + pontosPorCamada[indice] + " pts\n";
            }

            indice++;
        }

        return relatorio;
    }

    // Informa quantas fases foram registradas.
    public int getQuantidadeRegistrada() {
        return quantidadeRegistrada;
    }
}
