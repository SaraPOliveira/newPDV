package view;

import javax.swing.*;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Sobre extends JDialog {

    // Painéis
    private JPanel pnlView;
    private JPanel pnlHeader;
    private JPanel pnlConteiner;
    private JPanel pnlSobre;

    // Labels
    private JLabel lblLogo;
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JLabel lblSobre;
    private JLabel lblDescricao;
    private JLabel lblVersao;
    private JLabel lblTecnologias;
    private JLabel lblDesenvolvedor;
    private JLabel lblAno;
    private JLabel lblFooter;

    // Botão
    private JButton btnFechar;
    private JPanel pnlFooter;

    // CONSTRUTOR
    public Sobre() {

        // Configuração da janela
        setSize(480, 500);
        setTitle("LoyalPay — Sobre");
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        setContentPane(pnlView);
        setModal(true);

        // Ícone da janela
        ImageIcon icone = new ImageIcon(
                getClass().getResource("/icons/informacoes.png")
        );
        setIconImage(icone.getImage());

        // Borda arredondada
        pnlSobre.setBorder(new BordaArredondada(35));

        // Configuração do botão
        btnFechar.putClientProperty("FlatLaf.style", "arc: 10");
        btnFechar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnFechar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Evento do botão Fechar
        btnFechar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    } // Fim do construtor

} // Fim da classe Sobre