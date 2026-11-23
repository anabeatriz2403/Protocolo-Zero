package protocolozero;

// Terceira fase: resolver os cálculos dos leitores biométricos.
public class TravaBiometrica extends Desafios {

    public TravaBiometrica() {
        super("Trava Biométrica");
    }

    @Override
    public String getEnunciado() {

        return "TRAVA BIOMETRICA ATIVADA!\n\n"
             + "Descubra o codigo de acesso.\n\n"
             + "DIGITAL: 18 pontos. Descarte 1/3.\n"
             + "ROSTO: 36 pontos. Utilize metade.\n"
             + "IRIS: 48 padroes. Utilize 1/4.\n\n"
             + "Junte os tres resultados nesta ordem:\n"
             + "Digital + Rosto + Iris.\n\n"
             + "Digite o codigo:";
    }

  

    // Calcula o código e verifica a resposta do jogador.
@Override
public boolean verificarResposta(String resposta) {

    // Calcula os resultados dos leitores biométricos.
    int digital = 18 - 18 / 3;
    int rosto = 36 / 2;
    int iris = 48 / 4;

    // Junta os três resultados.
    String codigo = "" + digital + rosto + iris;

    try {

        // Converte os códigos para números inteiros.
        int respostaNumerica = Integer.parseInt(resposta);
        int codigoCorreto = Integer.parseInt(codigo);

        // Verifica o tamanho e o valor da resposta.
        return resposta.length() == 6 &&
               respostaNumerica == codigoCorreto;

    } catch (NumberFormatException erro) {

        // Trata entradas que não podem ser convertidas.
        return false;
    }
}
}
