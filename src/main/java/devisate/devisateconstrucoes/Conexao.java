
package devisate.devisateconstrucoes;

import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final Dotenv dotenv = Dotenv.load();

    public static Connection getConexao() {

        final String link = dotenv.get("DB_URL");
        final String user = dotenv.get("DB_USER");
        final String senha = dotenv.get("DB_PASSWORD");

        try {
            return DriverManager.getConnection(link, user, senha);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
