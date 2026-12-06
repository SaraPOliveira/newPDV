package view;

import connection.ConnectionFactory;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import service.RelatorioService;
import org.openpdf.text.DocumentException;
import java.io.IOException;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Criar a herança com JFrame
public class PDV extends JFrame {

    // Instanciar o Service
    private final RelatorioService relatorioService =
            new RelatorioService();

    // Componentes do UI Designer - (Painéis)
    private JPanel pnlView;
    private JPanel pnlSidebar;
    private JPanel pnlDashboard;
    private JPanel pnlLogo;
    private JPanel pnlMenu;
    private JPanel pnlTopo;
    private JPanel pnlConteudo;
    private JPanel pnlBody;
    private JPanel pnlFooter;

    // Cards
    private JPanel cardProdutos;
    private JPanel cardClientes;
    private JPanel cardVendas;
    private JPanel cardReceita;
    private JPanel cardEstoque;
    private JPanel cardSemEstoque;

    // Titúlos
    private JLabel lblLogo;
    private JLabel lblSubLogo;
    private JLabel lblData;
    private JLabel lblBanco;
    private JLabel lblDataBase;

    // Ícones dos cards
    private JLabel iconeProdutos;
    private JLabel iconeClientes;
    private JLabel iconeVendas;
    private JLabel iconeReceita;
    private JLabel IconeEstoqueBaixo;
    private JLabel iconeSemEstoque;
    private JLabel lblSubP;
    private JLabel lblSubC;
    private JLabel lblSubV;
    private JLabel lblSubR;
    private JLabel lblSubE;
    private JLabel lblSubS;

    // Botões
    private JButton btnFornecedores;
    private JButton btnProdutos;
    private JButton btnVendas;
    private JButton btnRelatorios;
    private JButton btnSobre;
    private JButton btnSair;

    // Tabela
    private JPanel pnlVendas;
    private JLabel lblVendas;


    // CONSTRUTOR
    public PDV() {

        // Configuração da janela
        setSize(1020, 750);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("LOYALPay — Sua frente de caixa rápida e inteligente.");

        // Ícone da janela
        ImageIcon icone = new ImageIcon(
                getClass().getResource("/icons/favicon.png")
        );
        setIconImage(icone.getImage());

        // Centralizar janela
        setLocationRelativeTo(null);

        setResizable(false);

        // Incluir formulário do UI Designer
        setContentPane(pnlView);

        // Mãozinha nos botões - janela principal
        btnFornecedores.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnProdutos.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnVendas.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRelatorios.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSobre.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSair.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Atualizar data
        atualizarData();

        // Testar conexão com o banco
        verificarConexao();

        // Evento dos botões (criandia (instanciando) janelas)
        // ----------
        // Evento do botão Fornecedores
        btnFornecedores.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fornecedores();
            }
        });

        // Evento do botão Produtos
        btnProdutos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                produtos();
            }
        });

        // Evento do botão Relatórios
        btnRelatorios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                relatorio();
            }
        });

        // Evento do botão Sobre
        btnSobre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sobre();
            }
        });

        // Evento do botão Sair
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });


        //Arredondar bordas
        cardProdutos.setBorder(new BordaArredondada(20));
        cardClientes.setBorder(new BordaArredondada(20));
        cardVendas.setBorder(new BordaArredondada(20));
        cardReceita.setBorder(new BordaArredondada(20));
        cardEstoque.setBorder(new BordaArredondada(20));
        cardSemEstoque.setBorder(new BordaArredondada(20));


    }// Fim do construtor

    // TESTAR A CONEXÃO COM O BANCO
    private void verificarConexao() {

        ConnectionFactory conexao = new ConnectionFactory();

        if (conexao.testarConexao() == true) {

            lblBanco.setText("Banco Conectado");

            lblDataBase.setIcon(new ImageIcon(
                    getClass().getResource("/icons/db_ligado.png")
            ));

        } else {

            lblBanco.setText("Banco Desconectado");

            lblDataBase.setIcon(new ImageIcon(
                    getClass().getResource("/icons/db_deslig.png")
            ));
        }
    }

    // OBTER A DATA
    private void atualizarData() {

        LocalDate hoje = LocalDate.now();

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        lblData.setText(hoje.format(formato));
    }

    // ABRIR A JANELA FORNECEDORES
    private void fornecedores() {

        Fornecedores fornecedores = new Fornecedores();

        fornecedores.setVisible(true);
    }

    // ABRIR A JANELA PRODUTOS
    private void produtos() {

        Produtos produtos = new Produtos();

        produtos.setVisible(true);
    }

    // ABRIR A JANELA SOBRE
    private void sobre() {

        Sobre sobre = new Sobre();

        sobre.setVisible(true);
    }

    // GERAR RELATÓRIO
    private void relatorio() {

        try {

            // Executar o Service
            relatorioService.gerarRelatorioProdutos();

            JOptionPane.showMessageDialog(
                    this,
                    "Relatório gerado com sucesso!"
            );

        } catch (SQLException | IOException | DocumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao gerar relatório: " + e.getMessage()
            );
        }
    }


}// Fim da classe PDV