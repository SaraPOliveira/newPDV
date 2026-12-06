package dao;

import connection.ConnectionFactory;
import model.Fornecedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    // CRUD Create ========================
    public void adicionar(Fornecedor fornecedor)
            throws SQLException {

        String sql = "insert into fornecedores "
                + "(nome, fone, email) values (?, ?, ?)";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, fornecedor.getNome());
            comando.setString(2, fornecedor.getFone());
            comando.setString(3, fornecedor.getEmail());

            comando.executeUpdate();
        }
    }
    // Fim CRUD Create ====================


    // CRUD Read ==========================
    public Fornecedor buscarPorNome(String nome)
            throws SQLException {

        String sql = "select * from fornecedores "
                + "where nome like ? "
                + "order by (nome = ?) desc, idFornecedor limit 1";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, "%" + nome + "%");
            comando.setString(2, nome);

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    Fornecedor fornecedor = new Fornecedor();

                    fornecedor.setIdFornecedor(
                            resultado.getInt("idFornecedor"));

                    fornecedor.setNome(
                            resultado.getString("nome"));

                    fornecedor.setFone(
                            resultado.getString("fone"));

                    fornecedor.setEmail(
                            resultado.getString("email"));

                    return fornecedor;
                }
            }
        }

        return null;
    }
    // Fim CRUD Read ======================


    // CRUD Update ========================
    public boolean editar(Fornecedor fornecedor)
            throws SQLException {

        String sql = "update fornecedores set "
                + "nome = ?, fone = ?, email = ? "
                + "where idFornecedor = ?";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, fornecedor.getNome());
            comando.setString(2, fornecedor.getFone());
            comando.setString(3, fornecedor.getEmail());
            comando.setInt(4, fornecedor.getIdFornecedor());

            return comando.executeUpdate() > 0;
        }
    }
    // Fim CRUD Update ====================


    // Listar nome e ID dos fornecedores
    // Método disponibilizado pelo professor
    public List<Fornecedor> listarFornecedores()
            throws SQLException {

        String sql = "select idFornecedor, nome "
                + "from fornecedores order by nome";

        List<Fornecedor> fornecedores = new ArrayList<>();

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Fornecedor fornecedor = new Fornecedor();

                fornecedor.setIdFornecedor(
                        resultado.getInt("idFornecedor"));

                fornecedor.setNome(
                        resultado.getString("nome"));

                fornecedores.add(fornecedor);
            }

            return fornecedores;
        }
    }
    // Fim listar fornecedores =============
}