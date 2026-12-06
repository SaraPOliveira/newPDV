package controller;

import dao.ProdutoDAO;
import model.Produto;

import java.math.BigDecimal;
import java.sql.SQLException;

public class ProdutoController {

    // Instanciar o DAO
    private ProdutoDAO produtoDAO =
            new ProdutoDAO();

    // CRUD Create ========================
    public void adicionar(Produto produto)
            throws SQLException {

        validarProduto(produto);

        produtoDAO.adicionar(produto);
    }
    // Fim CRUD Create ====================


    // CRUD Read ==========================
    public Produto buscarPorNome(String nome)
            throws SQLException {

        if (nome == null || nome.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o nome para a busca.");
        }

        return produtoDAO.buscarPorNome(nome.trim());
    }
    // Fim CRUD Read ======================


    // Buscar pelo código de barras ========
    public Produto buscarPorCodigoBarras(String codigoBarras)
            throws SQLException {

        if (codigoBarras == null
                || codigoBarras.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o código de barras.");
        }

        if (codigoBarras.trim().length() > 20) {

            throw new IllegalArgumentException(
                    "Código de barras inválido.");
        }

        return produtoDAO.buscarPorCodigoBarras(
                codigoBarras.trim());
    }
    // Fim buscar código de barras =========


    // CRUD Update ========================
    public boolean editar(Produto produto)
            throws SQLException {

        if (produto.getIdProduto() <= 0) {

            throw new IllegalArgumentException(
                    "Busque um produto antes de editar.");
        }

        validarProduto(produto);

        return produtoDAO.editar(produto);
    }
    // Fim CRUD Update ====================


    // Validar os dados do produto
    private void validarProduto(Produto produto) {

        // Validar nome
        if (produto.getNome() == null
                || produto.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o nome do produto.");
        }

        produto.setNome(produto.getNome().trim());

        if (produto.getNome().length() > 100) {

            throw new IllegalArgumentException(
                    "O nome deve ter até 100 caracteres.");
        }

        // Validar código de barras
        if (produto.getCodigoBarras() != null) {

            if (produto.getCodigoBarras().trim().isEmpty()) {

                produto.setCodigoBarras(null);

            } else if (produto.getCodigoBarras().length() > 20) {

                throw new IllegalArgumentException(
                        "Código de barras inválido.");
            }
        }

        // Validar categoria
        if (produto.getCategoria() == null
                || produto.getCategoria().equals("Selecione")) {

            throw new IllegalArgumentException(
                    "Selecione uma categoria.");
        }

        // Validar preço de venda
        if (produto.getPreco() == null
                || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Informe um preço de venda válido.");
        }

        // Validar preço de custo
        if (produto.getCusto() == null
                || produto.getCusto().compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "Informe um preço de custo válido.");
        }

        // Validar quantidade
        if (produto.getQuantidade() < 0) {

            throw new IllegalArgumentException(
                    "Quantidade inválida.");
        }

        // Validar estoque mínimo
        if (produto.getEstoque() < 0) {

            throw new IllegalArgumentException(
                    "Estoque mínimo inválido.");
        }

        // Validar fornecedor
        if (produto.getIdFornecedor() <= 0) {

            throw new IllegalArgumentException(
                    "Selecione um fornecedor.");
        }
    }
}