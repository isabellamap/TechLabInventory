package model;

// Servidor é uma subclasse de AtivoTI.
public class Servidor extends AtivoTI {

    private String ipEstatico;
    private String sistemaOperacional;

    public Servidor(int id, String nome, String patrimonio, double valor,
                    String ipEstatico, String sistemaOperacional) {

        super(id, nome, patrimonio, valor);
        setIpEstatico(ipEstatico);
        setSistemaOperacional(sistemaOperacional);
    }

    public String getIpEstatico() {
        return ipEstatico;
    }

    public void setIpEstatico(String ipEstatico) {

        if (ipEstatico == null || ipEstatico.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O IP estático não pode ficar vazio."
            );
        }

        this.ipEstatico = ipEstatico;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {

        if (sistemaOperacional == null ||
                sistemaOperacional.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O sistema operacional não pode ficar vazio."
            );
        }

        this.sistemaOperacional = sistemaOperacional;
    }

    // Implementação do cálculo de manutenção do servidor.
    @Override
    public double calcularCustoManutencaoMensal() {
        return 500.00;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", IP='" + ipEstatico + '\''
                + ", Sistema Operacional='" + sistemaOperacional + '\'';
    }
}

