package model;

public class Servidor extends AtivoTI {

    private String ipEstatico;
    private String sistemaOperacional;

    public Servidor(int id, String nome, String patrimonio, double valor,
                    String ipEstatico, String sistemaOperacional) {

        super(id, nome, patrimonio, valor);
        this.ipEstatico = ipEstatico;
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getIpEstatico() {
        return ipEstatico;
    }

    public void setIpEstatico(String ipEstatico) {
        this.ipEstatico = ipEstatico;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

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
