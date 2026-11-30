package model;

public class DispositivoRede extends AtivoTI {

    private String tipoDispositivo;
    private int quantidadePortas;

    public DispositivoRede(int id, String nome, String patrimonio, double valor,
                           String tipoDispositivo, int quantidadePortas) {

        super(id, nome, patrimonio, valor);
        this.tipoDispositivo = tipoDispositivo;
        this.quantidadePortas = quantidadePortas;
    }

    public String getTipoDispositivo() {
        return tipoDispositivo;
    }

    public void setTipoDispositivo(String tipoDispositivo) {
        this.tipoDispositivo = tipoDispositivo;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    @Override
    public double calcularCustoManutencaoMensal() {
        return 100.00;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Tipo='" + tipoDispositivo + '\''
                + ", Quantidade de portas=" + quantidadePortas;
    }
}
