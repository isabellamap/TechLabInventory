package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.AtivoTI;
import model.ChamadoSuporte;
import model.DispositivoRede;
import model.EstacaoTrabalho;
import model.Servidor;

public class ChamadoDAO {

    private Connection conexao;

    public ChamadoDAO(Connection conexao) {
        this.conexao = conexao;
    }

    // CREATE: salvar um chamado.
    public void salvar(ChamadoSuporte chamado) throws SQLException {

        String sql = """
            INSERT INTO chamados (descricao, status, ativo_id)
            VALUES (?, ?, ?)
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, chamado.getDescricao());
            stmt.setString(2, chamado.getStatus());
            stmt.setInt(3, chamado.getAtivo().getId());

            stmt.executeUpdate();
        }
    }

    // READ: listar chamados vinculados a um ativo.
    public List<ChamadoSuporte> listarPorAtivo(int ativoId)
            throws SQLException {

        List<ChamadoSuporte> chamados = new ArrayList<>();

        String sql = """
            SELECT id, descricao, status, ativo_id
            FROM chamados
            WHERE ativo_id = ?
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, ativoId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    // Objeto temporário para representar o ativo relacionado.
                    AtivoTI ativo = new EstacaoTrabalho(
                        rs.getInt("ativo_id"),
                        "Ativo relacionado",
                        "Não informado",
                        0,
                        "Não informado",
                        "Não informado"
                    );

                    ChamadoSuporte chamado = new ChamadoSuporte(
                        rs.getInt("id"),
                        rs.getString("descricao"),
                        rs.getString("status"),
                        ativo
                    );

                    chamados.add(chamado);
                }
            }
        }

        return chamados;
    }

    // READ: listar chamados com os dados completos dos ativos.
    public List<ChamadoSuporte> listarTodosComAtivo()
            throws SQLException {

        List<ChamadoSuporte> chamados = new ArrayList<>();

        String sql = """
            SELECT c.id AS chamado_id,
                   c.descricao,
                   c.status,
                   a.id AS ativo_id,
                   a.nome,
                   a.patrimonio,
                   a.valor,
                   a.tipo
            FROM chamados c
            INNER JOIN ativos a ON c.ativo_id = a.id
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("ativo_id");
                String nome = rs.getString("nome");
                String patrimonio = rs.getString("patrimonio");
                double valor = rs.getDouble("valor");
                String tipo = rs.getString("tipo");

                AtivoTI ativo;

                // Cria a subclasse de acordo com o tipo salvo no banco.
                switch (tipo) {

                    case "SERVIDOR":
                        ativo = new Servidor(
                            id, nome, patrimonio, valor,
                            "Não informado", "Não informado"
                        );
                        break;

                    case "REDE":
                        ativo = new DispositivoRede(
                            id, nome, patrimonio, valor,
                            "Não informado", 0
                        );
                        break;

                    case "ESTACAO":
                    default:
                        ativo = new EstacaoTrabalho(
                            id, nome, patrimonio, valor,
                            "Não informado", "Não informado"
                        );
                        break;
                }

                ChamadoSuporte chamado = new ChamadoSuporte(
                    rs.getInt("chamado_id"),
                    rs.getString("descricao"),
                    rs.getString("status"),
                    ativo
                );

                chamados.add(chamado);
            }
        }

        return chamados;
    }

    // DELETE: excluir um chamado pelo ID.
    public boolean excluir(int id) throws SQLException {

        String sql = "DELETE FROM chamados WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;
        }
    }
}
