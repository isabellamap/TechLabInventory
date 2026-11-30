import model.AtivoTI;
import model.DispositivoRede;
import model.EstacaoTrabalho;
import model.Servidor;

public class MainHeranca {

    public static void main(String[] args) {

        // Criando objetos das três subclasses.
        Servidor servidor = new Servidor(
            1,
            "Dell PowerEdge R740",
            "PAT-2026-001",
            25000.00,
            "192.168.1.100",
            "Ubuntu Server 22.04"
        );

        EstacaoTrabalho estacao = new EstacaoTrabalho(
            2,
            "Dell OptiPlex",
            "PAT-2026-002",
            4500.00,
            "Financeiro",
            "Dell 24 polegadas"
        );

        DispositivoRede dispositivo = new DispositivoRede(
            3,
            "Cisco Catalyst",
            "PAT-2026-003",
            3500.50,
            "Switch",
            24
        );

        // Polimorfismo: um array da classe base recebe
        // objetos das três subclasses.
        AtivoTI[] inventario = {
            servidor,
            estacao,
            dispositivo
        };

        System.out.println("=== TECHLAB INVENTORY ===");
        System.out.println("RELATÓRIO DE ATIVOS\n");

        for (AtivoTI ativo : inventario) {
            System.out.println(ativo);
            System.out.println("--------------------------------");
        }

        // Testando o acesso aos atributos específicos.
        System.out.println("\n=== DETALHES DOS SERVIDORES ===");

        for (AtivoTI ativo : inventario) {

            if (ativo instanceof Servidor) {

                Servidor srv = (Servidor) ativo;

                System.out.println("IP: " + srv.getIpEstatico());
                System.out.println("Sistema: "
                        + srv.getSistemaOperacional());
            }
        }
    }
}
