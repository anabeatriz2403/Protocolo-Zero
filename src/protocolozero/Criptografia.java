package protocolozero;

// Segunda fase: decifrar uma palavra usando a substituição de letras.
public class Criptografia extends Desafios {

    public Criptografia() {
        super("Criptografia");
    }

    @Override
    public String getEnunciado() {

        return "MENSAGEM CRIPTOGRAFADA!\n\n"
             + "TJTUFNB\n\n"
             + "DICA: cada letra foi substituida pela proxima letra\n"
             + "do alfabeto. Para descobrir a palavra original,\n"
             + "volte uma posicao no alfabeto.\n\n"
             + "Digite a palavra original:";
    }

   
    @Override
    public boolean verificarResposta(String resposta) {

        // A comparação não diferencia letras maiúsculas e minúsculas.
        return resposta.equalsIgnoreCase("SISTEMA");
    }
}
