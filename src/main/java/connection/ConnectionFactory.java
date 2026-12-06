package connection;

import java.io.FileInputStream;
import java.io.IOException;

import java.nio.file.Path;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.Properties;

public class ConnectionFactory {

    // Conectar ao banco de dados
    public Connection conectar() throws SQLException {

        Properties propriedades = new Properties();

        // Localizar o arquivo db.properties
        Path arquivo = Path.of(
                System.getProperty("user.home"),
                "PDV", "config", "db.properties"
        );

        // Ler as configurações do arquivo
        try (FileInputStream entrada =
                     new FileInputStream(arquivo.toFile())) {

            propriedades.load(entrada);

        } catch (IOException e) {
            throw new SQLException("Erro ao ler db.properties.", e);
        }

        // Realizar a conexão
        return DriverManager.getConnection(
                propriedades.getProperty("db.url"),
                propriedades.getProperty("db.user"),
                propriedades.getProperty("db.password")
        );
    }

    // Testar a conexão
    public boolean testarConexao() {

        try (Connection conexao = conectar()) {

            return conexao.isValid(3);

        } catch (SQLException e) {

            System.err.println(e.getMessage());
            return false;
        }
    }
}