package view;

import controller.FornecedorController;
import model.Fornecedor;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.sql.SQLException;

public class Fornecedores extends JDialog {

    // Componentes do UI Designer - (Painéis)
    private JPanel pnlView;
    private JPanel pnlHeader;
    private JPanel pnlConteiner;
    private JPanel pnlFornecedores;
    private JPanel pnlFooter;
    private JPanel pnlBody;

    // Titúlo
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    private JLabel lblID;
    private JLabel lblNome;
    private JLabel lblFone;
    private JLabel lblEmail;
    private JLabel lblFooter;

    // Campo de Texto
    private JTextField txtID;
    private JTextField txtNome;
    private JTextField txtEmail;

    // Botões
    private JButton btnBuscar;
    private JButton btnAdicionar;
    private JButton btnEditar;
    private JButton btnLimpar;
    private JButton btnSair;
    private JTextField txtFone;


    // Instanciar o Controller
    private final FornecedorController fornecedorController =
            new FornecedorController();


    // CONSTRUTOR
    public Fornecedores() {

        // Configuração da janela
        setSize(650, 465);
        setTitle("LOYALPay — Cadastro de Fornecedores");

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        setResizable(false);
        setLocationRelativeTo(null);
        setContentPane(pnlView);
        setModal(true);

        ImageIcon icone = new ImageIcon(getClass().getResource("/icons/favicon.png"));
        setIconImage(icone.getImage());

        // Impedir alteração manual do ID
        txtID.setEditable(false);

        // Desabilitar edição inicialmente
        btnEditar.setEnabled(false);

        // Associar Enter ao botão Buscar
        getRootPane().setDefaultButton(btnBuscar);

        // Bordas arredondadas
        pnlFornecedores.setBorder(new BordaArredondada(35));

        // Eventos dos botões
        // Adicionar
        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarFornecedor();
            }
        });
        // Buscar
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarFornecedor();
            }
        });
        // Editar
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarFornecedor();
            }
        });
        // Limpar
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpar();
            }
        });
        // Sair
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        // Mãozinha nos botões - janela de produtos
        btnAdicionar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLimpar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSair.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));

    }
    // Fim do construtor


    // CRUD Create ========================
    private void adicionarFornecedor() {

        try {

            // Instanciar o Model
            Fornecedor fornecedor = new Fornecedor();

            // Capturar os dados
            fornecedor.setNome(txtNome.getText());
            fornecedor.setFone(txtFone.getText());
            fornecedor.setEmail(txtEmail.getText());

            // Executar o Controller
            fornecedorController.adicionar(fornecedor);

            JOptionPane.showMessageDialog(
                    this,
                    "Fornecedor cadastrado com sucesso!"
            );

            limpar();

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao cadastrar fornecedor: " + e.getMessage()
            );
        }
    }
    // Fim CRUD Create ====================


    // CRUD Read ==========================
    private void buscarFornecedor() {

        // Impedir edição de um registro anterior
        txtID.setText(null);
        btnEditar.setEnabled(false);
        btnAdicionar.setEnabled(true);

        try {

            Fornecedor fornecedor =
                    fornecedorController.buscarPorNome(
                            txtNome.getText());

            if (fornecedor != null) {

                // Preencher os campos
                txtID.setText(String.valueOf(
                        fornecedor.getIdFornecedor()));

                txtNome.setText(fornecedor.getNome());
                txtFone.setText(fornecedor.getFone());
                txtEmail.setText(fornecedor.getEmail());

                // Controlar os botões
                btnAdicionar.setEnabled(false);
                btnEditar.setEnabled(true);

            } else {

                txtFone.setText(null);
                txtEmail.setText(null);

                JOptionPane.showMessageDialog(
                        this,
                        "Fornecedor não encontrado."
                );
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao buscar fornecedor: " + e.getMessage()
            );
        }
    }
    // Fim CRUD Read ======================


    // CRUD Update ========================
    private void editarFornecedor() {

        try {

            if (txtID.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Busque um fornecedor antes de editar.");
            }

            // Instanciar o Model
            Fornecedor fornecedor = new Fornecedor();

            // Capturar os dados
            fornecedor.setIdFornecedor(
                    Integer.parseInt(txtID.getText()));

            fornecedor.setNome(txtNome.getText());
            fornecedor.setFone(txtFone.getText());
            fornecedor.setEmail(txtEmail.getText());

            // Executar o Controller
            boolean atualizado =
                    fornecedorController.editar(fornecedor);

            if (atualizado == true) {

                JOptionPane.showMessageDialog(
                        this,
                        "Fornecedor atualizado com sucesso!"
                );

                limpar();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Nenhum fornecedor foi atualizado."
                );
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao editar fornecedor: " + e.getMessage()
            );
        }
    }
    // Fim CRUD Update ====================


    // LIMPAR CAMPOS
    private void limpar() {

        txtID.setText(null);
        txtNome.setText(null);
        txtFone.setText(null);
        txtEmail.setText(null);

        btnAdicionar.setEnabled(true);
        btnEditar.setEnabled(false);

        txtNome.requestFocusInWindow();
    }

} // Fim da classe Fornecedores