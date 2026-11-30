package model;

// DispositivoRede é uma subclasse de AtivoTI.
public class DispositivoRede extends AtivoTI {

    private String tipoDispositivo;
    private int quantidadePortas;

    public DispositivoRede(int id, String nome, String patrimonio, double valor,
                           String tipoDispositivo, int quantidadePortas) {

        super(id, nome, patrimonio, valor);
        setTipoDispositivo(tipoDispositivo);
        setQuantidadePortas(quantidadePortas);
    }

    public String getTipoDispositivo() {
        return tipoDispositivo;
    }

    public void setTipoDispositivo(String tipoDispositivo) {

        if (tipoDispositivo == null || tipoDispositivo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O tipo do dispositivo não pode ficar vazio."
            );
        }

        this.tipoDispositivo = tipoDispositivo;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {

        if (quantidadePortas < 1) {
            throw new IllegalArgumentException(
                    "A quantidade de portas deve ser maior que zero."
            );
        }

        this.quantidadePortas = quantidadePortas;
    }

    // Implementação do cálculo de manutenção do dispositivo de rede.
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

