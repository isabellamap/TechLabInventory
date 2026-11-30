import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Classe responsável pela conexão e inicialização do banco SQLite.
public class ConexaoBanco implements IConexaoBD {

    private static final String URL = "jdbc:sqlite:techlab.db";

    @Override
    public Connection obterConexao() throws FalhaConexaoBDException {

        try {
            Connection conexao = DriverManager.getConnection(URL);

            try (Statement stmt = conexao.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON;");
            }

            return conexao;

        } catch (SQLException e) {
            throw new FalhaConexaoBDException(
                    "Não foi possível conectar ao banco de dados.", e);
        }
    }

    // Verifica se uma coluna já existe na tabela.
    private boolean colunaExiste(
            Statement stmt, String tabela, String coluna)
            throws SQLException {

        String sql = "PRAGMA table_info(" + tabela + ")";

        try (ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                if (coluna.equals(rs.getString("name"))) {
                    return true;
                }
            }
        }

        return false;
    }

    // Adiciona uma coluna somente quando ela ainda não existe.
    private void adicionarColuna(
            Statement stmt, String tabela, String coluna, String definicao)
            throws SQLException {

        if (!colunaExiste(stmt, tabela, coluna)) {
            stmt.execute(
                    "ALTER TABLE " + tabela
                    + " ADD COLUMN " + coluna + " " + definicao
            );
        }
    }

    // Cria e atualiza a estrutura do banco sem apagar os registros existentes.
    public void inicializarBanco()
            throws SQLException, FalhaConexaoBDException {

        String sqlAtivos = """
            CREATE TABLE IF NOT EXISTS ativos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                patrimonio TEXT NOT NULL,
                valor REAL NOT NULL,
                tipo TEXT NOT NULL DEFAULT 'ESTACAO'
            );
        """;

        String sqlChamados = """
            CREATE TABLE IF NOT EXISTS chamados (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                descricao TEXT NOT NULL,
                status TEXT NOT NULL,
                ativo_id INTEGER NOT NULL,
                FOREIGN KEY (ativo_id) REFERENCES ativos(id)
            );
        """;

        try (Connection conexao = obterConexao();
             Statement stmt = conexao.createStatement()) {

            stmt.execute(sqlAtivos);
            stmt.execute(sqlChamados);

            // Novas informações gerais dos ativos.
            adicionarColuna(stmt, "ativos", "data_aquisicao",
                    "TEXT NOT NULL DEFAULT ''");

            adicionarColuna(stmt, "ativos", "status",
                    "TEXT NOT NULL DEFAULT 'ATIVO'");

            // Informações específicas de servidores.
            adicionarColuna(stmt, "ativos", "ip_estatico",
                    "TEXT NOT NULL DEFAULT 'Não informado'");

            adicionarColuna(stmt, "ativos", "sistema_operacional",
                    "TEXT NOT NULL DEFAULT 'Não informado'");

            // Informações específicas de estações de trabalho.
            adicionarColuna(stmt, "ativos", "setor",
                    "TEXT NOT NULL DEFAULT 'Não informado'");

            adicionarColuna(stmt, "ativos", "monitor",
                    "TEXT NOT NULL DEFAULT 'Não informado'");

            // Informações específicas de dispositivos de rede.
            adicionarColuna(stmt, "ativos", "tipo_dispositivo",
                    "TEXT NOT NULL DEFAULT 'Não informado'");

            adicionarColuna(stmt, "ativos", "quantidade_portas",
                    "INTEGER NOT NULL DEFAULT 1");

            // Preenche a data dos ativos antigos.
            stmt.execute("""
                UPDATE ativos
                SET data_aquisicao = date('now')
                WHERE data_aquisicao = ''
            """);

            // Garante que a coluna tipo exista.
            adicionarColuna(stmt, "ativos", "tipo",
                    "TEXT NOT NULL DEFAULT 'ESTACAO'");

            // Atualizações da tabela de chamados.
            adicionarColuna(stmt, "chamados", "titulo",
                    "TEXT NOT NULL DEFAULT 'Chamado de suporte'");

            adicionarColuna(stmt, "chamados", "prioridade",
                    "TEXT NOT NULL DEFAULT 'MEDIA'");

            adicionarColuna(stmt, "chamados", "data_abertura",
                    "TEXT NOT NULL DEFAULT ''");

            stmt.execute("""
                UPDATE chamados
                SET data_abertura = datetime('now')
                WHERE data_abertura = ''
            """);
        }
    }
}



