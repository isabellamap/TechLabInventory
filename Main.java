import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import dao.AtivoDAO;
import dao.ChamadoDAO;
import dto.AtivoDTO;
import dto.ChamadoDTO;
import model.AtivoTI;
import model.ChamadoSuporte;
import model.DispositivoRede;
import model.EstacaoTrabalho;
import model.Servidor;
import model.StatusAtivoInvalidoException;
import service.AtivoService;

public class Main {

    public static void main(String[] args) {

        try {
            ConexaoBanco banco = new ConexaoBanco();

            IConexaoBD conexaoBD = banco;

            banco.inicializarBanco();

            try (Connection conexao = conexaoBD.obterConexao()) {

                try (var stmt = conexao.createStatement()) {
                    stmt.execute("PRAGMA foreign_keys = ON;");
                }

                AtivoDAO ativoDAO = new AtivoDAO(conexao);
                ChamadoDAO chamadoDAO = new ChamadoDAO(conexao);

                AtivoService ativoService = new AtivoService();

                // =========================================
                // TESTE DE PERSISTÊNCIA DAS TRÊS SUBCLASSES
                // =========================================

                System.out.println("\n=== TESTE DAS SUBCLASSES ===");

                List<AtivoTI> ativosTeste = new ArrayList<>();

                AtivoTI servidor = new Servidor(
                        0,
                        "Servidor Dell PowerEdge",
                        "PAT-2026-002",
                        12000.00,
                        "192.168.0.10",
                        "Ubuntu Server"
                );

                AtivoTI estacao = new EstacaoTrabalho(
                        0,
                        "Desktop Dell OptiPlex",
                        "PAT-2026-003",
                        5200.00,
                        "Administrativo",
                        "Dell 24 polegadas"
                );

                AtivoTI dispositivo = new DispositivoRede(
                        0,
                        "Switch Cisco",
                        "PAT-2026-004",
                        2500.00,
                        "Switch",
                        24
                );

                // Cadastra os três tipos no banco.
                ativoDAO.inserir(servidor);
                ativoDAO.inserir(estacao);
                ativoDAO.inserir(dispositivo);

                // Recupera os ativos cadastrados.
                List<AtivoTI> todosAtivos = ativoDAO.listar();

                for (AtivoTI ativo : todosAtivos) {

                    if (ativo.getCodigoPatrimonio().equals("PAT-2026-002")
                            || ativo.getCodigoPatrimonio().equals("PAT-2026-003")
                            || ativo.getCodigoPatrimonio().equals("PAT-2026-004")) {

                        ativosTeste.add(ativo);
                        System.out.println(ativo);
                    }
                }

                // Confere se os três tipos foram recuperados.
                System.out.println("\n=== VERIFICAÇÃO DOS TIPOS ===");

                for (AtivoTI ativo : ativosTeste) {
                    System.out.println(
                            "Tipo recuperado: " +
                            ativo.getClass().getSimpleName()
                    );
                }

                // =========================================
                // CADASTRO E CONSULTA DE ATIVOS
                // =========================================

                System.out.println("\n=== ATIVOS CADASTRADOS ===");

                AtivoTI novoAtivo = new EstacaoTrabalho(
                        0,
                        "Notebook Dell Latitude",
                        "PAT-2026-001",
                        4500.00,
                        "TI",
                        "Dell 24 polegadas"
                );

                ativoDAO.inserir(novoAtivo);

                List<AtivoTI> ativos = ativoDAO.listar();

                for (AtivoTI ativo : ativos) {
                    System.out.println(ativo);
                }

                if (ativos.isEmpty()) {
                    System.out.println("Nenhum ativo cadastrado.");
                    return;
                }

                AtivoTI ativoSalvo = null;

                // Localiza o notebook utilizado nos testes.
                for (AtivoTI ativo : ativos) {
                    if (ativo.getCodigoPatrimonio().equals("PAT-2026-001")) {
                        ativoSalvo = ativo;
                    }
                }

                if (ativoSalvo == null) {
                    System.out.println("Ativo de teste não encontrado.");
                    return;
                }

                // Carrega os ativos do banco para a lista em memória.
                for (AtivoTI ativo : ativos) {
                    ativoService.adicionar(ativo);
                }

                // =========================================
                // BUSCAS, FILTROS E ORDENAÇÕES
                // =========================================

                System.out.println("\n=== BUSCA POR ID ===");
                System.out.println(
                        ativoService.buscarPorId(ativoSalvo.getId())
                );

                System.out.println("\n=== BUSCA POR MODELO ===");
                ativoService.buscarPorModelo("Notebook")
                        .forEach(System.out::println);

                System.out.println("\n=== FILTRO POR STATUS ===");
                ativoService.filtrarPorStatus("ATIVO")
                        .forEach(System.out::println);

                System.out.println("\n=== FILTRO POR VALOR MÍNIMO ===");
                ativoService.filtrarPorValorMinimo(1000.00)
                        .forEach(System.out::println);

                System.out.println("\n=== ORDENAÇÃO POR VALOR ===");
                ativoService.ordenarPorValor()
                        .forEach(System.out::println);

                System.out.println("\n=== ORDENAÇÃO POR MODELO ===");
                ativoService.ordenarPorModelo()
                        .forEach(System.out::println);

                System.out.println("\n=== ORDENAÇÃO POR DATA ===");
                ativoService.ordenarPorDataAquisicao()
                        .forEach(System.out::println);

                // =========================================
                // TESTE DE DTO DE ATIVO
                // =========================================

                System.out.println("\n=== ATIVOS EM DTO ===");

                List<AtivoDTO> ativosDTO = ativos.stream()
                        .map(AtivoDTO::new)
                        .collect(Collectors.toList());

                ativosDTO.forEach(System.out::println);

                // =========================================
                // TESTE DE VALIDAÇÃO
                // =========================================

                System.out.println("\n=== TESTE DE STATUS INVÁLIDO ===");

                try {
                    ativoSalvo.setStatus("QUEBRADO");

                } catch (StatusAtivoInvalidoException e) {
                    System.out.println(
                            "Erro de validação: " + e.getMessage()
                    );
                }

                // =========================================
                // CRUD DE CHAMADOS
                // =========================================

                System.out.println("\n=== CADASTRO DE CHAMADO ===");

                ChamadoSuporte chamado = new ChamadoSuporte(
                        0,
                        "Troca de teclado",
                        "Teclado do notebook apresenta defeito.",
                        "ALTA",
                        LocalDateTime.now(),
                        "ABERTO",
                        ativoSalvo
                );

                chamadoDAO.salvar(chamado);

                System.out.println("Chamado registrado com sucesso!");

                List<ChamadoSuporte> chamados =
                        chamadoDAO.listarPorAtivo(ativoSalvo.getId());

                if (chamados.isEmpty()) {
                    System.out.println("Nenhum chamado encontrado.");
                    return;
                }

                ChamadoSuporte chamadoSalvo =
                        chamados.get(chamados.size() - 1);

                // =========================================
                // BUSCA DE CHAMADO POR ID
                // =========================================

                System.out.println("\n=== BUSCA DE CHAMADO POR ID ===");

                ChamadoSuporte chamadoEncontrado =
                        chamadoDAO.buscarPorId(chamadoSalvo.getId());

                System.out.println(chamadoEncontrado);

                // =========================================
                // ATUALIZAÇÃO DE CHAMADO
                // =========================================

                System.out.println("\n=== ATUALIZAÇÃO DE CHAMADO ===");

                chamadoSalvo.setTitulo("Troca de teclado e revisão");
                chamadoSalvo.setDescricao(
                        "Teclado substituído e equipamento revisado."
                );
                chamadoSalvo.setPrioridade("MEDIA");
                chamadoSalvo.setStatus("EM_ANDAMENTO");

                boolean chamadoAtualizado =
                        chamadoDAO.atualizar(chamadoSalvo);

                if (chamadoAtualizado) {
                    System.out.println("Chamado atualizado com sucesso!");
                } else {
                    System.out.println("Não foi possível atualizar o chamado.");
                }

                System.out.println("\n=== CHAMADO APÓS ATUALIZAÇÃO ===");

                ChamadoSuporte chamadoAtualizadoBanco =
                        chamadoDAO.buscarPorId(chamadoSalvo.getId());

                System.out.println(chamadoAtualizadoBanco);

                // =========================================
                // TESTE DE DTO DE CHAMADO
                // =========================================

                System.out.println("\n=== CHAMADO EM DTO ===");

                ChamadoDTO chamadoDTO =
                        new ChamadoDTO(chamadoAtualizadoBanco);

                System.out.println(chamadoDTO);

                // =========================================
                // CONSULTA COM INNER JOIN
                // =========================================

                System.out.println(
                        "\n=== CHAMADOS COM DADOS DOS ATIVOS ==="
                );

                List<ChamadoSuporte> chamadosComAtivo =
                        chamadoDAO.listarTodosComAtivo();

                chamadosComAtivo.forEach(System.out::println);

                // =========================================
                // ATUALIZAÇÃO DE ATIVO
                // =========================================

                System.out.println("\n=== ATUALIZAÇÃO DE ATIVO ===");

                ativoSalvo.setModelo("Notebook Dell Latitude 5420");
                ativoSalvo.setValor(4800.00);

                boolean ativoAtualizado =
                        ativoDAO.atualizar(ativoSalvo);

                if (ativoAtualizado) {
                    System.out.println("Ativo atualizado com sucesso!");
                }

                // =========================================
                // TESTE DE EXCLUSÃO
                // =========================================

                System.out.println("\n=== TESTE DE EXCLUSÃO ===");

                try {
                    ativoDAO.excluir(ativoSalvo.getId());

                } catch (SQLException e) {
                    System.out.println(
                            "Não foi possível excluir o ativo: "
                                    + e.getMessage()
                    );
                }

                boolean chamadoExcluido =
                        chamadoDAO.excluir(chamadoSalvo.getId());

                if (chamadoExcluido) {
                    System.out.println("Chamado excluído com sucesso!");
                }

                boolean ativoExcluido =
                        ativoDAO.excluir(ativoSalvo.getId());

                if (ativoExcluido) {
                    System.out.println("Ativo excluído com sucesso!");
                }

                // =========================================
                // EXCLUSÕES DE REGISTROS INEXISTENTES
                // =========================================

                System.out.println(
                        "\n=== EXCLUSÃO DE CHAMADO INEXISTENTE ==="
                );

                if (!chamadoDAO.excluir(9999)) {
                    System.out.println(
                            "Nenhum chamado encontrado com esse ID."
                    );
                }

                System.out.println(
                        "\n=== EXCLUSÃO DE ATIVO INEXISTENTE ==="
                );

                if (!ativoDAO.excluir(9999)) {
                    System.out.println(
                            "Nenhum ativo encontrado com esse ID."
                    );
                }

                // =========================================
                // LIMPEZA DOS ATIVOS DE TESTE
                // =========================================

                System.out.println("\n=== LIMPEZA DOS ATIVOS DE TESTE ===");

                for (AtivoTI ativo : ativosTeste) {
                    if (ativoDAO.excluir(ativo.getId())) {
                        System.out.println(
                                "Ativo de teste excluído: "
                                + ativo.getCodigoPatrimonio()
                        );
                    }
                }
            }

        } catch (FalhaConexaoBDException e) {
            System.out.println("Falha ao conectar ao banco de dados:");
            System.out.println(e.getMessage());
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Erro ao acessar o banco de dados:");
            e.printStackTrace();
        }
    }
}





