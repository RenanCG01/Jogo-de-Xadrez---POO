package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StartScreen extends JFrame {
    private static final long serialVersionUID = 1L;
    private String userName = "Jogador";

    public StartScreen() {
        setTitle("Xadrez - Menu Inicial");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Jogo de Xadrez", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 36));
        title.setForeground(new Color(50, 120, 220));
        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3, 1, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        JButton btnStart = new JButton("Iniciar Jogo");
        JButton btnUser = new JButton("Definir Nome de Usuário");
        JButton btnRules = new JButton("Regras");

        btnStart.setFont(new Font("SansSerif", Font.BOLD, 22));
        btnUser.setFont(new Font("SansSerif", Font.PLAIN, 18));
        btnRules.setFont(new Font("SansSerif", Font.PLAIN, 18));

        btnStart.addActionListener(e -> {
            SoundManager.stopMenuMusic(); // encerra música do menu
            dispose();
            ChessGUI.launchWithUser(userName);
        });

        btnUser.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Digite seu nome:", userName);
            if (name != null && !name.trim().isEmpty()) userName = name.trim();
        });

        btnRules.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Regras básicas do Xadrez:\n\n"
                + "- O objetivo é dar xeque-mate ao rei adversário.\n"
                + "- Cada peça tem seu próprio movimento.\n"
                + "- Roque, promoção e en passant são suportados.\n"
                + "- Para mais detalhes, consulte um guia oficial.",
                "Regras do Jogo", JOptionPane.INFORMATION_MESSAGE);
        });

        centerPanel.add(btnStart);
        centerPanel.add(btnUser);
        centerPanel.add(btnRules);

        add(centerPanel, BorderLayout.CENTER);

        // Música de fundo do menu
        SoundManager.playMenuMusic();

        setVisible(true);
    }

    public static void main(String[] args) {
        new StartScreen();
    }
}