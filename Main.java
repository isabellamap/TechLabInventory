import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

import dao.AtivoDAO;
import dao.ChamadoDAO;
import model.AtivoTI;
import model.ChamadoSuporte;
import model.EstacaoTrabalho;

public class Main {

    public static void main(String[] args) {

        try {
            // Inicializa o banco de dados.
            ConexaoBanco.inicializarBanco();

            try (Connection conexao =
                    DriverManager.getConnection("jdbc:sqlite:techlab.db")) {

                // Ativa as chaves estrangeiras.
                try (var stmt = conexao.createStatement()) {
                    stmt.execute("PRAGMA foreign_keys = ON;");
                }

                AtivoDAO ativoDAO = new AtivoDAO(conexao);
                ChamadoDAO chamadoDAO = new ChamadoDAO(conexao);

                // Criando uma estação de trabalho.
                AtivoTI novoAtivo = new EstacaoTrabalho(
                    0,
                    "Notebook Dell Latitude",
                    "PAT-2026-001",
                    4500.00,
                    "TI",
                    "Dell 24 polegadas"
                );

                // CREATE: inserir ativo.
                ativoDAO.inserir(novoAtivo);

                // READ: listar ativos.
                List<AtivoTI> ativos = ativoDAO.listar();

                System.out.println("=== ATIVOS CADASTRADOS ===");

                for (AtivoTI ativo : ativos) {
                    System.out.println(ativo);
                }

                if (ativos.isEmpty()) {
                    System.out.println("Nenhum ativo cadastrado.");
                    return;
                }

                // Recuperar o último ativo da lista.
                AtivoTI ativoSalvo = ativos.get(ativos.size() - 1);

                // Criar e salvar um chamado.
                ChamadoSuporte chamado = new ChamadoSuporte(
                    0,
                    "Troca de teclado defeituoso",
                    "ABERTO",
                    ativoSalvo
                );

                chamadoDAO.salvar(chamado);

                System.out.println("\nChamado registrado com sucesso!");

                // UPDATE: atualizar os dados do ativo.
                ativoSalvo.setModelo("Notebook Dell Latitude 5420");
                ativoSalvo.setValor(4800.00);

                boolean atualizado = ativoDAO.atualizar(ativoSalvo);

                if (atualizado) {
                    System.out.println("\nAtivo atualizado com sucesso!");
                }

                // Listar chamados vinculados ao ativo.
                System.out.println("\n=== CHAMADOS DO ATIVO ===");

                List<ChamadoSuporte> chamados =
                    chamadoDAO.listarPorAtivo(ativoSalvo.getId());

                for (ChamadoSuporte c : chamados) {
                    System.out.println(c);
                }

                // Testar INNER JOIN.
                System.out.println(
                    "\n=== CHAMADOS COM DADOS COMPLETOS DOS ATIVOS ==="
                );

                List<ChamadoSuporte> chamadosComAtivo =
                    chamadoDAO.listarTodosComAtivo();

                for (ChamadoSuporte c : chamadosComAtivo) {
                    System.out.println(c);
                }

                // Tentar excluir o ativo enquanto possui chamado.
                System.out.println("\n=== TESTE DE EXCLUSÃO ===");

                try {
                    ativoDAO.excluir(ativoSalvo.getId());

                } catch (SQLException e) {
                    System.out.println(
                        "Não foi possível excluir o ativo: "
                        + e.getMessage()
                    );
                }

                // Excluir os chamados associados.
                for (ChamadoSuporte c : chamados) {
                    chamadoDAO.excluir(c.getId());
                }

                // Agora excluir o ativo.
                boolean excluido = ativoDAO.excluir(ativoSalvo.getId());

                if (excluido) {
                    System.out.println("Ativo excluído com sucesso!");
                }

                // Testar exclusão de ID inexistente.
                System.out.println(
                    "\n=== TESTE DE EXCLUSÃO DE ID INEXISTENTE ==="
                );

                boolean exclusaoInexistente = ativoDAO.excluir(9999);

                if (!exclusaoInexistente) {
                    System.out.println(
                        "Aviso: Nenhum ativo foi localizado com o ID informado."
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao acessar o banco de dados:");
            e.printStackTrace();
        }
    }
}
