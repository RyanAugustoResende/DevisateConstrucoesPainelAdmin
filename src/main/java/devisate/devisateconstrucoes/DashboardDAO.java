package devisate.devisateconstrucoes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardDAO {

    public int buscarTotalProdutos() throws SQLException {

        String sql = """
            SELECT COUNT(*)
            FROM vw_mostrar_equipamentos
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    public int buscarTotalClientes() throws SQLException {

        String sql = """
            SELECT COUNT(*)
            FROM usuarios WHERE perfil = 'CLIENTE'
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }
    public int buscarTotalLocacoes() throws SQLException {

        String sql = """
            SELECT COUNT(*)
            FROM locacoes
        """;

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }
    public int[] buscarLocacoesPorMes(int ano) {

        int[] valores = new int[12];

        String sql = """
        SELECT MONTH(data_inicio) AS mes,
               COUNT(*) AS total_locacoes
        FROM locacoes
        WHERE YEAR(data_inicio) = ?
          AND status <> 'CANCELADA'
        GROUP BY MONTH(data_inicio)
        ORDER BY mes
    """;

        try (Connection conexao = Conexao.getConexao();
             PreparedStatement smt = conexao.prepareStatement(sql)) {

            smt.setInt(1, ano);

            try (ResultSet rs = smt.executeQuery()) {

                while (rs.next()) {

                    int mes = rs.getInt("mes");
                    int total = rs.getInt("total_locacoes");

                    valores[mes - 1] = total;
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao consultar locações: " + e.getMessage());
        }

        return valores;
    }
}