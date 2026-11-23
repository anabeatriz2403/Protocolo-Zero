package protocolozero;

import java.util.ArrayList;

// Classe principal: inicia o programa.
public class Main {

    public static void main(String[] args) {

        // Cria o ArrayList que armazena os desafios.
        ArrayList<Desafios> camadas = new ArrayList<Desafios>();

        // Cria os objetos dos quatro desafios.
        camadas.add(new Firewall());
        camadas.add(new Criptografia());
        camadas.add(new TravaBiometrica());
        camadas.add(new Core());

        // Passa os desafios para o construtor do jogo.
        // Aplicação do conceito de agregação.
        Jogo jogo = new Jogo(camadas);

        // Inicia o menu principal.
        jogo.iniciar();
    }
}