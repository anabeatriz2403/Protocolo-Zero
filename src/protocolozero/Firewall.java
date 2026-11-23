package protocolozero;

// Primeira fase: descobrir a senha que libera o firewall.
public class Firewall extends Desafios {

    // Construtor da classe.
    public Firewall() {
        super("Firewall");
    }

    // Apresenta o enunciado do desafio.
    @Override
    public String getEnunciado() {

        return "FIREWALL ATIVADO!\n\n"
             + "Descubra a senha de 4 digitos.\n"
             + "Os digitos vao de 1 a 6 e nao se repetem.\n\n"
             + "PISTAS:\n"
             + "1. 4325: dois digitos certos, nas posicoes corretas.\n"
             + "2. 3641: tres digitos certos, dois nas posicoes corretas.\n"
             + "3. 1264: todos os digitos estao certos, mas nenhum\n"
             + "   esta na posicao correta.\n\n"
             + "Digite a senha:";
    }

  
    // Verifica a senha e trata possíveis erros de conversão.
@Override
public boolean verificarResposta(String resposta) {

    try {

        // Converte a resposta para um número inteiro.
        int senha = Integer.parseInt(resposta);

        // Verifica o tamanho e o valor da senha.
        return resposta.length() == 4 && senha == 4621;

    } catch (NumberFormatException erro) {

        // Entradas não numéricas são consideradas incorretas.
        return false;
    }
}
}