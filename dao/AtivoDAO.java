package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.AtivoTI;
import model.DispositivoRede;
import model.EstacaoTrabalho;
import model.Servidor;

public class AtivoDAO {

    private Connection conexao;

    public AtivoDAO(Connection conexao) {
        this.conexao = conexao;
    }

    // CREATE
    public void inserir(AtivoTI ativo) throws SQLException {

        String sql = """
            INSERT INTO ativos (nome, patrimonio, valor, tipo)
            VALUES (?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, ativo.getModelo());
            stmt.setString(2, ativo.getCodigoPatrimonio());
            stmt.setDouble(3, ativo.getValor());
            stmt.setString(4, identificarTipo(ativo));
            stmt.executeUpdate();
        }
    }

    // READ
    public List<AtivoTI> listar() throws SQLException {

        List<AtivoTI> ativos = new ArrayList<>();

        String sql = """
            SELECT id, nome, patrimonio, valor, tipo
            FROM ativos
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ativos.add(criarAtivo(rs));
            }
        }

        return ativos;
    }

    // UPDATE
    public boolean atualizar(AtivoTI ativo) throws SQLException {

        String sql = """
            UPDATE ativos
            SET nome = ?, patrimonio = ?, valor = ?, tipo = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, ativo.getModelo());
            stmt.setString(2, ativo.getCodigoPatrimonio());
            stmt.setDouble(3, ativo.getValor());
            stmt.setString(4, identificarTipo(ativo));
            stmt.setInt(5, ativo.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean excluir(int id) throws SQLException {

        String sqlVerificar =
                "SELECT COUNT(*) FROM chamados WHERE ativo_id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sqlVerificar)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    throw new SQLException(
                        "O ativo possui chamados vinculados e não pode ser excluído."
                    );
                }
            }
        }

        String sqlExcluir = "DELETE FROM ativos WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sqlExcluir)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }

    // Identifica a subclasse do equipamento.
    private String identificarTipo(AtivoTI ativo) {

        if (ativo instanceof Servidor) {
            return "SERVIDOR";
        }

        if (ativo instanceof EstacaoTrabalho) {
            return "ESTACAO";
        }

        if (ativo instanceof DispositivoRede) {
            return "REDE";
        }

        throw new IllegalArgumentException(
            "Tipo de equipamento não reconhecido."
        );
    }

    // Cria a subclasse correta com os dados do banco.
    private AtivoTI criarAtivo(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String patrimonio = rs.getString("patrimonio");
        double valor = rs.getDouble("valor");
        String tipo = rs.getString("tipo");

        switch (tipo) {
            case "SERVIDOR":
                return new Servidor(
                    id, nome, patrimonio, valor,
                    "Não informado", "Não informado"
                );

            case "ESTACAO":
                return new EstacaoTrabalho(
                    id, nome, patrimonio, valor,
                    "Não informado", "Não informado"
                );

            case "REDE":
                return new DispositivoRede(
                    id, nome, patrimonio, valor,
                    "Não informado", 0
                );

            default:
                throw new SQLException(
                    "Tipo de ativo desconhecido no banco: " + tipo
                );
        }
    }
}
