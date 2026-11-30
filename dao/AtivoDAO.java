package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.AtivoTI;
import model.DispositivoRede;
import model.EquipamentoNaoEncontradoException;
import model.EstacaoTrabalho;
import model.Servidor;

public class AtivoDAO {

    private Connection conexao;

    public AtivoDAO(Connection conexao) {
        if (conexao == null) {
            throw new IllegalArgumentException(
                    "A conexão com o banco não pode ser nula."
            );
        }
        this.conexao = conexao;
    }

    // Verifica se o ativo foi informado.
    private void validarAtivo(AtivoTI ativo) {
        if (ativo == null) {
            throw new IllegalArgumentException(
                    "O ativo não pode ser nulo."
            );
        }
    }

    // CREATE: cadastra um ativo com todos os seus atributos.
    public void inserir(AtivoTI ativo) throws SQLException {

        validarAtivo(ativo);

        String sql = """
            INSERT INTO ativos (
                nome, patrimonio, valor, tipo, data_aquisicao, status,
                ip_estatico, sistema_operacional,
                setor, monitor, tipo_dispositivo, quantidade_portas
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            preencherDados(stmt, ativo, false);
            stmt.executeUpdate();
        }
    }

    // READ: lista todos os ativos.
    public List<AtivoTI> listar() throws SQLException {

        List<AtivoTI> ativos = new ArrayList<>();

        String sql = "SELECT * FROM ativos";

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ativos.add(criarAtivo(rs));
            }
        }

        return ativos;
    }

    // READ: busca um ativo pelo ID.
    public AtivoTI buscarPorId(int id)
            throws SQLException, EquipamentoNaoEncontradoException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID deve ser maior que zero."
            );
        }

        String sql = "SELECT * FROM ativos WHERE id = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return criarAtivo(rs);
                }
            }
        }

        throw new EquipamentoNaoEncontradoException(
                "Equipamento com ID " + id + " não encontrado."
        );
    }

    // UPDATE: atualiza todos os dados de um ativo.
    public boolean atualizar(AtivoTI ativo) throws SQLException {

        validarAtivo(ativo);

        if (ativo.getId() <= 0) {
            throw new IllegalArgumentException(
                    "O ID do ativo deve ser maior que zero para atualização."
            );
        }

        String sql = """
            UPDATE ativos
            SET nome = ?,
                patrimonio = ?,
                valor = ?,
                tipo = ?,
                data_aquisicao = ?,
                status = ?,
                ip_estatico = ?,
                sistema_operacional = ?,
                setor = ?,
                monitor = ?,
                tipo_dispositivo = ?,
                quantidade_portas = ?
            WHERE id = ?
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {

            preencherDados(stmt, ativo, true);
            return stmt.executeUpdate() > 0;
        }
    }

    // Preenche os parâmetros utilizados no INSERT e UPDATE.
    private void preencherDados(
            PreparedStatement stmt, AtivoTI ativo, boolean atualizar)
            throws SQLException {

        validarAtivo(ativo);

        int posicao = 1;

        stmt.setString(posicao++, ativo.getModelo());
        stmt.setString(posicao++, ativo.getCodigoPatrimonio());
        stmt.setDouble(posicao++, ativo.getValor());
        stmt.setString(posicao++, identificarTipo(ativo));
        stmt.setString(posicao++, ativo.getDataAquisicao().toString());
        stmt.setString(posicao++, ativo.getStatus());

        String ip = "Não informado";
        String sistema = "Não informado";
        String setor = "Não informado";
        String monitor = "Não informado";
        String tipoDispositivo = "Não informado";
        int portas = 1;

        if (ativo instanceof Servidor servidor) {
            ip = servidor.getIpEstatico();
            sistema = servidor.getSistemaOperacional();
        }

        if (ativo instanceof EstacaoTrabalho estacao) {
            setor = estacao.getSetor();
            monitor = estacao.getMonitor();
        }

        if (ativo instanceof DispositivoRede dispositivo) {
            tipoDispositivo = dispositivo.getTipoDispositivo();
            portas = dispositivo.getQuantidadePortas();
        }

        stmt.setString(posicao++, ip);
        stmt.setString(posicao++, sistema);
        stmt.setString(posicao++, setor);
        stmt.setString(posicao++, monitor);
        stmt.setString(posicao++, tipoDispositivo);
        stmt.setInt(posicao++, portas);

        if (atualizar) {
            stmt.setInt(posicao, ativo.getId());
        }
    }

    // DELETE: impede excluir ativos que possuem chamados vinculados.
    public boolean excluir(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID deve ser maior que zero."
            );
        }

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

    // Identifica qual subclasse representa o ativo.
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

    // Reconstrói o objeto com os dados recuperados do banco.
    private AtivoTI criarAtivo(ResultSet rs) throws SQLException {

        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String patrimonio = rs.getString("patrimonio");
        double valor = rs.getDouble("valor");
        String tipo = rs.getString("tipo");

        AtivoTI ativo;

        switch (tipo) {

            case "SERVIDOR":
                ativo = new Servidor(
                        id, nome, patrimonio, valor,
                        rs.getString("ip_estatico"),
                        rs.getString("sistema_operacional")
                );
                break;

            case "ESTACAO":
                ativo = new EstacaoTrabalho(
                        id, nome, patrimonio, valor,
                        rs.getString("setor"),
                        rs.getString("monitor")
                );
                break;

            case "REDE":
                ativo = new DispositivoRede(
                        id, nome, patrimonio, valor,
                        rs.getString("tipo_dispositivo"),
                        rs.getInt("quantidade_portas")
                );
                break;

            default:
                throw new SQLException(
                        "Tipo de ativo desconhecido no banco: " + tipo
                );
        }

        // Recupera os dados gerais do ativo.
        String data = rs.getString("data_aquisicao");

        if (data != null && !data.isEmpty()) {
            ativo.setDataAquisicao(LocalDate.parse(data));
        }

        ativo.setStatus(rs.getString("status"));

        return ativo;
    }
}


