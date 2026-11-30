package model;

public class EstacaoTrabalho extends AtivoTI {

    private String setor;
    private String monitor;

    public EstacaoTrabalho(int id, String nome, String patrimonio, double valor,
                           String setor, String monitor) {

        super(id, nome, patrimonio, valor);
        this.setor = setor;
        this.monitor = monitor;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getMonitor() {
        return monitor;
    }

    public void setMonitor(String monitor) {
        this.monitor = monitor;
    }

    @Override
    public double calcularCustoManutencaoMensal() {
        return 150.00;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Setor='" + setor + '\''
                + ", Monitor='" + monitor + '\'';
    }
}
