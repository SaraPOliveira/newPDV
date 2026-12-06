package controller;

import dao.FornecedorDAO;
import model.Fornecedor;

import java.sql.SQLException;

public class FornecedorController {

    // Instanciar o DAO
    private FornecedorDAO fornecedorDAO =
            new FornecedorDAO();

    // CRUD Create ========================
    public void adicionar(Fornecedor fornecedor)
            throws SQLException {

        validarFornecedor(fornecedor);

        fornecedorDAO.adicionar(fornecedor);
    }
    // Fim CRUD Create ====================


    // CRUD Read ==========================
    public Fornecedor buscarPorNome(String nome)
            throws SQLException {

        if (nome == null || nome.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o nome do fornecedor.");
        }

        return fornecedorDAO.buscarPorNome(nome.trim());
    }
    // Fim CRUD Read ======================


    // CRUD Update ========================
    public boolean editar(Fornecedor fornecedor)
            throws SQLException {

        if (fornecedor.getIdFornecedor() <= 0) {

            throw new IllegalArgumentException(
                    "Busque um fornecedor antes de editar.");
        }

        validarFornecedor(fornecedor);

        return fornecedorDAO.editar(fornecedor);
    }
    // Fim CRUD Update ====================


    // Validar os dados do fornecedor
    private void validarFornecedor(Fornecedor fornecedor) {

        if (fornecedor.getNome() == null
                || fornecedor.getNome().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o nome do fornecedor.");
        }

        if (fornecedor.getFone() == null
                || fornecedor.getFone().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Informe o telefone do fornecedor.");
        }

        fornecedor.setNome(fornecedor.getNome().trim());
        fornecedor.setFone(fornecedor.getFone().trim());

        if (fornecedor.getNome().length() > 50) {

            throw new IllegalArgumentException(
                    "O nome deve ter até 50 caracteres.");
        }

        if (fornecedor.getFone().length() > 20) {

            throw new IllegalArgumentException(
                    "O telefone deve ter até 20 caracteres.");
        }

        if (fornecedor.getEmail() != null
                && fornecedor.getEmail().length() > 50) {

            throw new IllegalArgumentException(
                    "O e-mail deve ter até 50 caracteres.");
        }
    }
}
