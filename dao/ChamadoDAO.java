package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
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

    // Verifica se o chamado e o ativo relacionado foram informados.
    private void validarChamado(ChamadoSuporte chamado) {

        if (chamado == null) {
            throw new IllegalArgumentException(
                    "O chamado não pode ser nulo."
            );
        }

        if (chamado.getAtivoRelacionado() == null) {
            throw new IllegalArgumentException(
                    "O chamado precisa estar relacionado a um ativo."
            );
        }
    }

    // CREATE: salvar um chamado com todos os seus dados.
    public void salvar(ChamadoSuporte chamado) throws SQLException {

        validarChamado(chamado);

        String sql = """
            INSERT INTO chamados
            (titulo, descricao, prioridade, data_abertura, status, ativo_id)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, chamado.getTitulo());
            stmt.setString(2, chamado.getDescricao());
            stmt.setString(3, chamado.getPrioridade());
            stmt.setString(4, chamado.getDataAbertura().toString());
            stmt.setString(5, chamado.getStatus());
            stmt.setInt(6, chamado.getAtivoRelacionado().getId());

            stmt.executeUpdate();
        }
    }

    // READ: listar chamados vinculados a um ativo.
    public List<ChamadoSuporte> listarPorAtivo(int ativoId)
            throws SQLException {

        List<ChamadoSuporte> chamados = new ArrayList<>();

        String sql = """
            SELECT c.id AS chamado_id,
                   c.titulo,
                   c.descricao,
                   c.prioridade,
                   c.data_abertura,
                   c.status,
                   a.id AS ativo_id,
                   a.nome,
                   a.patrimonio,
                   a.valor,
                   a.tipo,
                   a.ip_estatico,
                   a.sistema_operacional,
                   a.setor,
                   a.monitor,
                   a.tipo_dispositivo,
                   a.quantidade_portas
            FROM chamados c
            INNER JOIN ativos a ON c.ativo_id = a.id
            WHERE a.id = ?
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, ativoId);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    AtivoTI ativo = criarAtivo(rs);
                    chamados.add(criarChamado(rs, ativo));
                }
            }
        }

        return chamados;
    }

    // READ: listar todos os chamados com os dados dos ativos.
    public List<ChamadoSuporte> listarTodosComAtivo()
            throws SQLException {

        List<ChamadoSuporte> chamados = new ArrayList<>();

        String sql = """
            SELECT c.id AS chamado_id,
                   c.titulo,
                   c.descricao,
                   c.prioridade,
                   c.data_abertura,
                   c.status,
                   a.id AS ativo_id,
                   a.nome,
                   a.patrimonio,
                   a.valor,
                   a.tipo,
                   a.ip_estatico,
                   a.sistema_operacional,
                   a.setor,
                   a.monitor,
                   a.tipo_dispositivo,
                   a.quantidade_portas
            FROM chamados c
            INNER JOIN ativos a ON c.ativo_id = a.id
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                AtivoTI ativo = criarAtivo(rs);
                chamados.add(criarChamado(rs, ativo));
            }
        }

        return chamados;
    }

    // READ: buscar um chamado pelo ID.
    public ChamadoSuporte buscarPorId(int id) throws SQLException {

        String sql = """
            SELECT c.id AS chamado_id,
                   c.titulo,
                   c.descricao,
                   c.prioridade,
                   c.data_abertura,
                   c.status,
                   a.id AS ativo_id,
                   a.nome,
                   a.patrimonio,
                   a.valor,
                   a.tipo,
                   a.ip_estatico,
                   a.sistema_operacional,
                   a.setor,
                   a.monitor,
                   a.tipo_dispositivo,
                   a.quantidade_portas
            FROM chamados c
            INNER JOIN ativos a ON c.ativo_id = a.id
            WHERE c.id = ?
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    AtivoTI ativo = criarAtivo(rs);
                    return criarChamado(rs, ativo);
                }
            }
        }

        return null;
    }

    // UPDATE: atualizar os dados de um chamado.
    public boolean atualizar(ChamadoSuporte chamado)
            throws SQLException {

        validarChamado(chamado);

        String sql = """
            UPDATE chamados
            SET titulo = ?,
                descricao = ?,
                prioridade = ?,
                data_abertura = ?,
                status = ?,
                ativo_id = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, chamado.getTitulo());
            stmt.setString(2, chamado.getDescricao());
            stmt.setString(3, chamado.getPrioridade());
            stmt.setString(4, chamado.getDataAbertura().toString());
            stmt.setString(5, chamado.getStatus());
            stmt.setInt(6, chamado.getAtivoRelacionado().getId());
            stmt.setInt(7, chamado.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    // Monta o chamado utilizando os dados recuperados do banco.
    private ChamadoSuporte criarChamado(
            ResultSet rs, AtivoTI ativo) throws SQLException {

        LocalDateTime dataAbertura = LocalDateTime.parse(
                rs.getString("data_abertura")
        );

        return new ChamadoSuporte(
                rs.getInt("chamado_id"),
                rs.getString("titulo"),
                rs.getString("descricao"),
                rs.getString("prioridade"),
                dataAbertura,
                rs.getString("status"),
                ativo
        );
    }

    // Cria a subclasse correta de acordo com o tipo do equipamento.
    private AtivoTI criarAtivo(ResultSet rs) throws SQLException {

        int id = rs.getInt("ativo_id");
        String nome = rs.getString("nome");
        String patrimonio = rs.getString("patrimonio");
        double valor = rs.getDouble("valor");
        String tipo = rs.getString("tipo");

        switch (tipo) {

            case "SERVIDOR":
                return new Servidor(
                        id,
                        nome,
                        patrimonio,
                        valor,
                        rs.getString("ip_estatico"),
                        rs.getString("sistema_operacional")
                );

            case "REDE":
                return new DispositivoRede(
                        id,
                        nome,
                        patrimonio,
                        valor,
                        rs.getString("tipo_dispositivo"),
                        rs.getInt("quantidade_portas")
                );

            case "ESTACAO":
            default:
                return new EstacaoTrabalho(
                        id,
                        nome,
                        patrimonio,
                        valor,
                        rs.getString("setor"),
                        rs.getString("monitor")
                );
        }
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



