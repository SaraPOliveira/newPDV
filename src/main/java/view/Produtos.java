package view;

import controller.ProdutoController;
import dao.FornecedorDAO;
import model.Fornecedor;
import model.Produto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class Produtos extends JDialog{

    // Componentes do UI Designer - (Painéis)
    private JPanel pnlView;
    private JPanel pnlProdutos;
    private JPanel pnlHeader;
    private JPanel pnlConteiner;
    private JPanel pnlFooter;
    private JPanel pnlBarras;
    private JPanel pnlBody;

    // Campos de Texto
    private JTextField txtID;
    private JTextField txtNome;
    private JTextField txtPreco;
    private JTextField txtQuantidade;
    private JTextField txtCusto;
    private JTextField txtEstoque;
    private JTextField txtCodigoBarras;
    private JTextField txtIDFornecedor;

    // Titúlos
    private JLabel ID;
    private JLabel nome;
    private JLabel preco;
    private JLabel categoria;
    private JLabel estoqueMinimo;
    private JLabel precoCusto;
    private JLabel quantidade;
    private JLabel CodigoBarras;

    //Campo de seleção
    private JComboBox<String> cboCategoria;
    private JComboBox<String> cboFornecedor;

    // Botões
    private JButton btnAdicionar;
    private JButton btnLimpar;
    private JButton btnSair;
    private JButton btnBuscar;
    private JButton btnEditar;
    private JButton btnBarras;
    private JPanel pnlFornecedor;

    // Instanciar o Controller de Produtos
    private ProdutoController produtoController =
            new ProdutoController();

    // Instanciar o DAO de Fornecedores
    private FornecedorDAO fornecedorDAO =
            new FornecedorDAO();


    // CONSTRUTOR
    public Produtos() {

        // Configurações da janela
        setSize(750, 680);
        setTitle("LOYALPay — Cadastro de Produtos");
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        // Incluir formulário do UI Designer
        setContentPane(pnlView);

        // Janela modal
        setModal(true);

        // Ícone da janela
        ImageIcon icone = new ImageIcon(
                getClass().getResource("/icons/favicon.png"));

        setIconImage(icone.getImage());

        // Bloquear edição dos IDs
        txtID.setEditable(false);
        txtIDFornecedor.setEditable(false);

        // Categorias
        cboCategoria.removeAllItems();
        cboCategoria.addItem("Selecione");
        cboCategoria.addItem("Legumes");
        cboCategoria.addItem("Verduras");
        cboCategoria.addItem("Frutas");
        cboCategoria.addItem("Temperos e ervas");
        cboCategoria.addItem("Raízes e tubérculos");
        cboCategoria.addItem("Grãos e cereais");
        cboCategoria.addItem("Ovos");
        cboCategoria.addItem("Leguminosas");
        cboCategoria.addItem("Castanhas e sementes");
        cboCategoria.addItem("Frutas secas");
        cboCategoria.addItem("Bebidas naturais");
        cboCategoria.addItem("Outros");

        // Carregar fornecedores cadastrados
        carregarFornecedores();

        // Evento de seleção do fornecedor
        cboFornecedor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String selecionado =
                        (String) cboFornecedor.getSelectedItem();

                if (selecionado != null
                        && !selecionado.equals("Selecione")) {

                    String id = selecionado.split(" - ")[0];

                    txtIDFornecedor.setText(id);

                } else {

                    txtIDFornecedor.setText("");
                }
            }
        });

        // Evento do botão Adicionar
        btnAdicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarProduto();
            }
        });
        // Evento do botão Buscar
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProduto();
            }
        });
        // Evento do botão Editar
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarProduto();
            }
        });
        // Evento do botão Limpar
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpar();
            }
        });
        // Evento do botão Sair
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        // Evento do botão Código de Barras
        btnBarras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProduto();
            }
        });
        // Buscar ao pressionar Enter no código de barras
        txtCodigoBarras.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProduto();
            }
        });

        // Associar Enter ao botão Buscar
        getRootPane().setDefaultButton(btnBuscar);

        // Desabilitar o botão Editar
        btnEditar.setEnabled(false);

        // Arredondar bordas
        pnlProdutos.setBorder(new BordaArredondada(35));

        // Cursor de mãozinha nos botões
        btnAdicionar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLimpar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSair.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBarras.setCursor(new Cursor(Cursor.HAND_CURSOR));

    }
    // Fim do construtor


    // CRUD Create =================================
    private void adicionarProduto() {

        try {

            // Verificar se o fornecedor foi selecionado
            if (txtIDFornecedor.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Selecione um fornecedor.");
            }

            // Instanciar o Model
            Produto produto = new Produto();

            // Capturar os dados do formulário
            produto.setCodigoBarras(
                    txtCodigoBarras.getText().trim());

            produto.setNome(txtNome.getText());

            produto.setCategoria(
                    (String) cboCategoria.getSelectedItem());

            produto.setPreco(new BigDecimal(
                    txtPreco.getText().trim().replace(",", ".")));

            produto.setCusto(new BigDecimal(
                    txtCusto.getText().trim().replace(",", ".")));

            produto.setQuantidade(Integer.parseInt(
                    txtQuantidade.getText().trim()));

            produto.setEstoque(Integer.parseInt(
                    txtEstoque.getText().trim()));

            produto.setIdFornecedor(Integer.parseInt(
                    txtIDFornecedor.getText()));

            // Executar o Controller
            produtoController.adicionar(produto);

            // Mensagem de sucesso
            JOptionPane.showMessageDialog(
                    this,
                    "Produto cadastrado com sucesso!"
            );

            // Limpar os campos
            limpar();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe valores numéricos válidos."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao cadastrar produto: " + e.getMessage()
            );
        }
    }
    // Fim CRUD Create =============================


    // CRUD Read ===================================
    private void buscarProduto() {

        // Impedir edição de um produto anterior
        txtID.setText(null);
        btnEditar.setEnabled(false);
        btnAdicionar.setEnabled(true);

        try {

            // Capturar os dados da pesquisa
            String codigoBarras =
                    txtCodigoBarras.getText().trim();

            String nome =
                    txtNome.getText().trim();

            // Declarar o Model
            Produto produto;

            // Verificar o tipo de busca
            if (!codigoBarras.isEmpty()) {

                produto = produtoController.buscarPorCodigoBarras(
                        codigoBarras);

            } else {

                produto = produtoController.buscarPorNome(nome);
            }

            // Verificar se o produto existe
            if (produto != null) {

                // Preencher os campos
                txtID.setText(String.valueOf(
                        produto.getIdProduto()));

                txtCodigoBarras.setText(
                        produto.getCodigoBarras());

                txtNome.setText(
                        produto.getNome());

                cboCategoria.setSelectedItem(
                        produto.getCategoria());

                txtPreco.setText(
                        produto.getPreco().toPlainString());

                txtCusto.setText(
                        produto.getCusto().toPlainString());

                txtQuantidade.setText(String.valueOf(
                        produto.getQuantidade()));

                txtEstoque.setText(String.valueOf(
                        produto.getEstoque()));

                // Selecionar o fornecedor
                selecionarFornecedor(produto.getIdFornecedor());

                // Controlar os botões
                btnAdicionar.setEnabled(false);
                btnEditar.setEnabled(true);

            } else {

                txtPreco.setText(null);
                txtCusto.setText(null);
                txtQuantidade.setText(null);
                txtEstoque.setText(null);

                cboCategoria.setSelectedIndex(0);
                cboFornecedor.setSelectedIndex(0);
                txtIDFornecedor.setText(null);

                JOptionPane.showMessageDialog(
                        this,
                        "Nenhum produto encontrado."
                );
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao buscar produto: " + e.getMessage()
            );
        }
    }
    // Fim CRUD Read ===============================


    // CRUD Update =================================
    private void editarProduto() {

        try {

            // Verificar se um produto foi encontrado
            if (txtID.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Busque um produto antes de editar.");
            }

            // Verificar se o fornecedor foi selecionado
            if (txtIDFornecedor.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Selecione um fornecedor.");
            }

            // Instanciar o Model
            Produto produto = new Produto();

            // Capturar os dados do formulário
            produto.setIdProduto(Integer.parseInt(
                    txtID.getText()));

            produto.setCodigoBarras(
                    txtCodigoBarras.getText().trim());

            produto.setNome(
                    txtNome.getText());

            produto.setCategoria(
                    (String) cboCategoria.getSelectedItem());

            produto.setPreco(new BigDecimal(
                    txtPreco.getText().trim().replace(",", ".")));

            produto.setCusto(new BigDecimal(
                    txtCusto.getText().trim().replace(",", ".")));

            produto.setQuantidade(Integer.parseInt(
                    txtQuantidade.getText().trim()));

            produto.setEstoque(Integer.parseInt(
                    txtEstoque.getText().trim()));

            produto.setIdFornecedor(Integer.parseInt(
                    txtIDFornecedor.getText()));

            // Executar o Controller
            boolean atualizado =
                    produtoController.editar(produto);

            // Verificar se o produto foi atualizado
            if (atualizado == true) {

                JOptionPane.showMessageDialog(
                        this,
                        "Produto atualizado com sucesso!"
                );

                limpar();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Nenhum produto foi atualizado."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe valores numéricos válidos."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao editar produto: " + e.getMessage()
            );
        }
    }
    // Fim CRUD Update =============================


    // SELECIONAR FORNECEDOR ========================
    private void selecionarFornecedor(int idFornecedor) {

        // Iniciar sem fornecedor selecionado
        cboFornecedor.setSelectedIndex(0);
        txtIDFornecedor.setText(null);

        // Percorrer os itens do ComboBox
        for (int i = 1; i < cboFornecedor.getItemCount(); i++) {

            // Obter o item
            String item = cboFornecedor.getItemAt(i);

            // Separar o ID do nome
            String id = item.split(" - ")[0];

            // Verificar se o ID corresponde ao fornecedor
            if (Integer.parseInt(id) == idFornecedor) {

                cboFornecedor.setSelectedIndex(i);

                txtIDFornecedor.setText(id);

                break;
            }
        }
    }
    // Fim selecionar fornecedor ===================


    // CARREGAR FORNECEDORES
    private void carregarFornecedores() {

        // Limpar a lista
        cboFornecedor.removeAllItems();

        // Texto padrão
        cboFornecedor.addItem("Selecione");

        try {

            // Instanciar a lista de fornecedores
            List<Fornecedor> fornecedores =
                    fornecedorDAO.listarFornecedores();

            // Percorrer a lista de fornecedores
            for (Fornecedor fornecedor : fornecedores) {

                // Adicionar ID e nome ao ComboBox
                cboFornecedor.addItem(
                        fornecedor.getIdFornecedor()
                                + " - " + fornecedor.getNome());
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao carregar fornecedores: "
                            + e.getMessage()
            );
        }
    }
    // Fim carregar fornecedores


    // LIMPAR CAMPOS ===============================
    private void limpar() {

        // Limpar campos de texto
        txtID.setText(null);
        txtCodigoBarras.setText(null);
        txtNome.setText(null);
        txtPreco.setText(null);
        txtCusto.setText(null);
        txtQuantidade.setText(null);
        txtEstoque.setText(null);
        txtIDFornecedor.setText(null);

        // Limpar campos de seleção
        cboCategoria.setSelectedIndex(0);
        cboFornecedor.setSelectedIndex(0);

        // Habilitar o botão Adicionar
        btnAdicionar.setEnabled(true);

        // Desabilitar o botão Editar
        btnEditar.setEnabled(false);

        // Posicionar o cursor
        txtCodigoBarras.requestFocusInWindow();
    }
    // Fim limpar campos ===========================


}//Fim da classe
