package protocolozero;

// Quarta e última fase: organizar os módulos do núcleo.
public class Core extends Desafios {

    public Core() {
        super("Core");
    }

    @Override
    public String getEnunciado() {

        return "CORE: ORGANIZACAO DOS MODULOS\n\n"
             + "Organize os cinco modulos:"
             + "\nE = Energia | C = Contencao | A = Autenticacao"
             + "\nD = Dados | R = Rede\n\n"
             + "PISTAS:\n"
             + "1. Rede e o ultimo modulo.\n"
             + "2. Dados vem imediatamente antes de Rede.\n"
             + "3. Energia vem antes de Contencao.\n"
             + "4. Autenticacao vem depois de Contencao.\n"
             + "5. Contencao nao e o primeiro modulo.\n\n"
             + "Digite as cinco letras na ordem correta:";
    }

   
    @Override
    public boolean verificarResposta(String resposta) {

        // A única ordem que atende a todas as pistas é ECADR.
        return resposta.equalsIgnoreCase("ECADR");
    }
}
