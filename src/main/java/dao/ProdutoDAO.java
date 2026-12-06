
package dao;

import connection.ConnectionFactory;
import model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // CRUD Create ========================
    public void adicionar(Produto produto)
            throws SQLException {

        String sql = "insert into produtos "
                + "(codigoBarras, descricao, categoria, "
                + "precoVenda, precoCusto, quantidade, "
                + "estoqueMinimo, idFornecedor) "
                + "values (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, produto.getCodigoBarras());
            comando.setString(2, produto.getNome());
            comando.setString(3, produto.getCategoria());
            comando.setBigDecimal(4, produto.getPreco());
            comando.setBigDecimal(5, produto.getCusto());
            comando.setInt(6, produto.getQuantidade());
            comando.setInt(7, produto.getEstoque());
            comando.setInt(8, produto.getIdFornecedor());

            comando.executeUpdate();
        }
    }
    // Fim CRUD Create ====================


    // CRUD Read - Buscar por nome =========
    public Produto buscarPorNome(String nome)
            throws SQLException {

        String sql = "select * from produtos "
                + "where descricao like ? "
                + "order by (descricao = ?) desc, idProduto limit 1";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, "%" + nome + "%");
            comando.setString(2, nome);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    Produto produto = new Produto();

                    produto.setIdProduto(
                            resultado.getInt("idProduto"));

                    produto.setCodigoBarras(
                            resultado.getString("codigoBarras"));

                    produto.setNome(
                            resultado.getString("descricao"));

                    produto.setCategoria(
                            resultado.getString("categoria"));

                    produto.setPreco(
                            resultado.getBigDecimal("precoVenda"));

                    produto.setCusto(
                            resultado.getBigDecimal("precoCusto"));

                    produto.setQuantidade(
                            resultado.getInt("quantidade"));

                    produto.setEstoque(
                            resultado.getInt("estoqueMinimo"));

                    produto.setIdFornecedor(
                            resultado.getInt("idFornecedor"));

                    return produto;
                }
            }
        }

        return null;
    }
    // Fim CRUD Read ======================


    // CRUD Read - Buscar código de barras =
    public Produto buscarPorCodigoBarras(String codigoBarras)
            throws SQLException {

        String sql = "select * from produtos "
                + "where codigoBarras = ?";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, codigoBarras);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    Produto produto = new Produto();

                    produto.setIdProduto(
                            resultado.getInt("idProduto"));

                    produto.setCodigoBarras(
                            resultado.getString("codigoBarras"));

                    produto.setNome(
                            resultado.getString("descricao"));

                    produto.setCategoria(
                            resultado.getString("categoria"));

                    produto.setPreco(
                            resultado.getBigDecimal("precoVenda"));

                    produto.setCusto(
                            resultado.getBigDecimal("precoCusto"));

                    produto.setQuantidade(
                            resultado.getInt("quantidade"));

                    produto.setEstoque(
                            resultado.getInt("estoqueMinimo"));

                    produto.setIdFornecedor(
                            resultado.getInt("idFornecedor"));

                    return produto;
                }
            }
        }

        return null;
    }
    // Fim buscar código de barras =========


    // CRUD Update ========================
    public boolean editar(Produto produto)
            throws SQLException {

        String sql = "update produtos set "
                + "codigoBarras = ?, descricao = ?, "
                + "categoria = ?, precoVenda = ?, "
                + "precoCusto = ?, quantidade = ?, "
                + "estoqueMinimo = ?, idFornecedor = ? "
                + "where idProduto = ?";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, produto.getCodigoBarras());
            comando.setString(2, produto.getNome());
            comando.setString(3, produto.getCategoria());
            comando.setBigDecimal(4, produto.getPreco());
            comando.setBigDecimal(5, produto.getCusto());
            comando.setInt(6, produto.getQuantidade());
            comando.setInt(7, produto.getEstoque());
            comando.setInt(8, produto.getIdFornecedor());
            comando.setInt(9, produto.getIdProduto());

            return comando.executeUpdate() > 0;
        }
    }
    // Fim CRUD Update ====================


    // Listar produtos cadastrados =========
    public List<Produto> listarTodos()
            throws SQLException {

        String sql = "select * from produtos";

        List<Produto> produtos = new ArrayList<>();

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Produto produto = new Produto();

                produto.setIdProduto(
                        resultado.getInt("idProduto"));

                produto.setCodigoBarras(
                        resultado.getString("codigoBarras"));

                produto.setNome(
                        resultado.getString("descricao"));

                produto.setCategoria(
                        resultado.getString("categoria"));

                produto.setPreco(
                        resultado.getBigDecimal("precoVenda"));

                produto.setCusto(
                        resultado.getBigDecimal("precoCusto"));

                produto.setQuantidade(
                        resultado.getInt("quantidade"));

                produto.setEstoque(
                        resultado.getInt("estoqueMinimo"));

                produto.setIdFornecedor(
                        resultado.getInt("idFornecedor"));

                produtos.add(produto);
            }

            return produtos;
        }
    }
    // Fim listar produtos =================
}