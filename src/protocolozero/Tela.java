package protocolozero;

import javax.swing.*;
import java.awt.*;

// Centraliza a aparência e a criação das janelas do jogo.
public class Tela {
    private static final Color FUNDO = new Color(10, 12, 10);
    private static final Color VERDE = new Color(0, 255, 100);
    private static final Color BORDA = new Color(0, 120, 50);
    private static final Font FONTE = new Font("Consolas", Font.PLAIN, 16);

    // Define as cores e fontes usadas pelo JOptionPane.
    private static void configurar() {
        UIManager.put("OptionPane.background", FUNDO);
        UIManager.put("Panel.background", FUNDO);
        UIManager.put("OptionPane.messageForeground", VERDE);
        UIManager.put("Button.background", FUNDO);
        UIManager.put("Button.foreground", VERDE);
        UIManager.put("Button.font", FONTE);
        UIManager.put("Button.border", BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(VERDE),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)));
        UIManager.put("TextField.background", Color.BLACK);
        UIManager.put("TextField.foreground", VERDE);
        UIManager.put("TextField.caretForeground", VERDE);
        UIManager.put("TextField.font", FONTE);
    }

    // Monta o texto em linhas, centralizadas na horizontal e na vertical.
    private static JPanel criarPainel(String texto) {
        configurar();
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(FUNDO);
        painel.setPreferredSize(new Dimension(600, 350));
        painel.setBorder(BorderFactory.createLineBorder(BORDA, 2));
        JPanel linhas = new JPanel(new GridLayout(0, 1));
        linhas.setBackground(FUNDO);
        String[] partes = texto.split("\n", -1);
        for (String parte : partes) {
            JLabel linha = new JLabel(parte, SwingConstants.CENTER);
            linha.setFont(FONTE);
            linha.setForeground(VERDE);
            linhas.add(linha);
        }
        painel.add(linhas);
        return painel;
    }

    public static void mensagem(String texto) {
        String[] opcoes = {"[ OK ]"};
        menu(">> PROTOCOLO ZERO <<\n\n" + texto, "PROTOCOLO ZERO", opcoes);
    }

    public static String lerTexto(String pergunta) {

    // Cria o painel com o texto e a borda verde.
    JPanel painel = criarPainel(pergunta);

    // Cria a barra de entrada.
    JTextField campo = new JTextField(50);
    campo.setHorizontalAlignment(JTextField.CENTER);

    // Cria um painel para centralizar a entrada.
    JPanel entrada = new JPanel();
    entrada.setOpaque(false);
    entrada.add(campo);

    // Organiza o texto e a barra dentro do painel.
    JPanel conteudo = new JPanel(new BorderLayout());
    conteudo.setOpaque(false);
    conteudo.add(painel, BorderLayout.CENTER);
    conteudo.add(entrada, BorderLayout.SOUTH);

    // Transfere a borda verde para o painel completo.
    conteudo.setBorder(painel.getBorder());
    painel.setBorder(null);

    // Exibe a janela.
    int escolha = JOptionPane.showConfirmDialog(
            null,
            conteudo,
            "TERMINAL DE ACESSO",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
    );

    if (escolha == JOptionPane.OK_OPTION) {
        return campo.getText();
    }

    return null;
}

    public static int menu(String mensagem, String titulo, String[] opcoes) {
        int escolha = JOptionPane.showOptionDialog(null, criarPainel(mensagem),
            titulo, JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, opcoes, opcoes[0]);
        if (escolha == JOptionPane.CLOSED_OPTION) {
            System.exit(0);
        }
        return escolha;
    }
}
