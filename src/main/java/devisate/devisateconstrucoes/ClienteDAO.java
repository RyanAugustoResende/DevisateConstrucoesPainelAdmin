
package devisate.devisateconstrucoes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public List<Cliente> buscarTodos() {

        List<Cliente> clientes = new ArrayList<>();

        String sql = """
                SELECT id_usuario, nome, email, perfil,
                       ativo, documento, telefone, cidade,
                       estado, total_ativos, total_gerentes
                FROM vw_mostrar_clientes
                ORDER BY nome
                """;

        try (Connection conexao = Conexao.getConexao();
             PreparedStatement smt = conexao.prepareStatement(sql);
             ResultSet rs = smt.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente(
                        rs.getInt("id_usuario"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("perfil"),
                        rs.getBoolean("ativo"),
                        rs.getString("documento"),
                        rs.getString("telefone"),
                        rs.getString("cidade"),
                        rs.getString("estado"),
                        rs.getLong("total_ativos"),
                        rs.getLong("total_gerentes")
                );

                clientes.add(cliente);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao buscar clientes: " + e.getMessage(), e
            );
        }

        return clientes;
    }
}
