
package devisate.devisateconstrucoes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAO {

    public List<Equipamento> buscarTodos() {

        List<Equipamento> equipamentos = new ArrayList<>();

        String sql = """
                SELECT id_equipamento, nome, descricao,
                       categoria, marca, modelo, imagem,
                       disponivel, total, preco_dia,
                       preco_promocao
                FROM vw_mostrar_equipamentos
                """;

        try (Connection conexao = Conexao.getConexao();
             PreparedStatement smt = conexao.prepareStatement(sql);
             ResultSet rs = smt.executeQuery()) {

            while (rs.next()) {

                Equipamento equipamento = new Equipamento(
                        rs.getInt("id_equipamento"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        rs.getString("categoria"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("imagem"),
                        rs.getInt("disponivel"),
                        rs.getInt("total"),
                        rs.getDouble("preco_dia"),
                        rs.getDouble("preco_promocao")
                );

                equipamentos.add(equipamento);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao buscar equipamentos: " + e.getMessage(), e
            );
        }

        return equipamentos;
    }
}
