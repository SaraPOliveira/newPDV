package service;

import dao.ProdutoDAO;
import model.Produto;

import org.openpdf.text.*;
import org.openpdf.text.Font;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

import java.awt.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import java.sql.SQLException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.List;

public class RelatorioService {

    private final ProdutoDAO produtoDAO = new ProdutoDAO();

    public void gerarRelatorioProdutos()
            throws SQLException, IOException, DocumentException {

        // Buscar os produtos cadastrados (espera o retorno)
        List<Produto> produtos = produtoDAO.listarTodos();

        // Criar a pasta de relatórios
        File pasta = new File(
                System.getProperty("user.home"),
                "PDV/relatorios"
        );

        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        // Definir o arquivo PDF
        File arquivo = new File(pasta, "relatorio_produtos.pdf");

        // Criar o documento
        Document documento = new Document();

        try {
            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream(arquivo)
            );

            documento.open();

            // Título
            Font fonteTitulo = new Font(
                    Font.HELVETICA, 18, Font.BOLD
            );

            Paragraph titulo = new Paragraph(
                    "RELATÓRIO DE PRODUTOS", fonteTitulo
            );

            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            // Data e hora
            DateTimeFormatter formato =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            String dataHora =
                    LocalDateTime.now().format(formato);

            Paragraph data = new Paragraph(
                    "Data de emissão: " + dataHora
            );

            data.setAlignment(Element.ALIGN_CENTER);
            documento.add(data);

            documento.add(new Paragraph(" "));

            // Tabela
            PdfPTable tabela = new PdfPTable(5);

            tabela.setWidths(new float[]{
                    1.0f, 3.0f, 2.0f, 2.0f, 1.5f
            });

            tabela.setWidthPercentage(100);

            tabela.addCell("ID");
            tabela.addCell("Nome");
            tabela.addCell("Categoria");
            tabela.addCell("Preço");
            tabela.addCell("Quantidade");

            // Percorre a lista de objetos Produto
            for (Produto produto : produtos) {

                tabela.addCell(String.valueOf(produto.getIdProduto()));
                tabela.addCell(produto.getNome());
                tabela.addCell(produto.getCategoria());
                tabela.addCell("R$ " + produto.getPreco().toString());
                tabela.addCell(String.valueOf(produto.getQuantidade()));

            }

            documento.add(tabela);

            documento.add(new Paragraph(" "));

            // Total de produtos
            Font fonteTotal = new Font(
                    Font.HELVETICA, 10, Font.BOLD
            );

            Paragraph total = new Paragraph(
                    "Total de produtos: " + produtos.size(),
                    fonteTotal
            );

            total.setAlignment(Element.ALIGN_RIGHT);
            documento.add(total);

        } finally {
            if (documento.isOpen()) {
                documento.close();
            }
        }

        // Passo 6 do slide

        // Abrir o PDF no programa padrão
        if (Desktop.isDesktopSupported()
                && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {

            Desktop.getDesktop().open(arquivo);
        }
    }
}