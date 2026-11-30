package model;

// EstacaoTrabalho é uma subclasse de AtivoTI.
public class EstacaoTrabalho extends AtivoTI {

    private String setor;
    private String monitor;

    public EstacaoTrabalho(int id, String nome, String patrimonio, double valor,
                           String setor, String monitor) {

        super(id, nome, patrimonio, valor);
        setSetor(setor);
        setMonitor(monitor);
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {

        if (setor == null || setor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O setor não pode ficar vazio."
            );
        }

        this.setor = setor;
    }

    public String getMonitor() {
        return monitor;
    }

    public void setMonitor(String monitor) {

        if (monitor == null || monitor.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O monitor não pode ficar vazio."
            );
        }

        this.monitor = monitor;
    }

    // Implementação do cálculo de manutenção da estação.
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
