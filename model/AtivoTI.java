package model;

import java.time.LocalDate;

// Classe abstrata: não pode ser instanciada diretamente.
public abstract class AtivoTI {

    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private LocalDate dataAquisicao;
    private String status;
    private double valor;

    // Construtor vazio.
    public AtivoTI() {
    }

    // Construtor utilizado no cadastro de ativos.
    public AtivoTI(int id, String modelo, String codigoPatrimonio, double valor) {
        setId(id);
        setModelo(modelo);
        setCodigoPatrimonio(codigoPatrimonio);
        setValor(valor);
        setDataAquisicao(LocalDate.now());
        setStatus("ATIVO");
    }

    // Construtor completo.
    public AtivoTI(int id, String codigoPatrimonio, String modelo,
                   LocalDate dataAquisicao, String status, double valor) {

        setId(id);
        setCodigoPatrimonio(codigoPatrimonio);
        setModelo(modelo);
        setDataAquisicao(dataAquisicao);
        setStatus(status);
        setValor(valor);
    }

    // Cada equipamento calcula seu próprio custo de manutenção.
    public abstract double calcularCustoManutencaoMensal();

    public int getId() {
        return id;
    }

    public void setId(int id) {

        if (id < 0) {
            throw new IllegalArgumentException(
                    "O ID não pode ser negativo."
            );
        }

        this.id = id;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {

        if (codigoPatrimonio == null ||
                codigoPatrimonio.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O código de patrimônio não pode ficar vazio."
            );
        }

        this.codigoPatrimonio = codigoPatrimonio;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {

        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O modelo não pode ficar vazio."
            );
        }

        this.modelo = modelo;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {

        if (dataAquisicao == null) {
            throw new IllegalArgumentException(
                    "A data de aquisição não pode ser nula."
            );
        }

        if (dataAquisicao.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "A data de aquisição não pode ser futura."
            );
        }

        this.dataAquisicao = dataAquisicao;
    }

    public String getStatus() {
        return status;
    }

    // Valida o status antes de alterar o equipamento.
    public void setStatus(String status) {

        if (status == null ||
                !(status.equals("ATIVO") ||
                  status.equals("EM_MANUTENCAO") ||
                  status.equals("INATIVO"))) {

            throw new StatusAtivoInvalidoException(
                    "Status inválido! Utilize ATIVO, EM_MANUTENCAO ou INATIVO."
            );
        }

        this.status = status;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {

        if (valor < 0 || Double.isNaN(valor) ||
                Double.isInfinite(valor)) {
            throw new IllegalArgumentException(
                    "O valor do equipamento deve ser válido e não negativo."
            );
        }

        this.valor = valor;
    }

    @Override
    public String toString() {
        return "AtivoTI{" +
                "id=" + id +
                ", codigoPatrimonio='" + codigoPatrimonio + '\'' +
                ", modelo='" + modelo + '\'' +
                ", dataAquisicao=" + dataAquisicao +
                ", status='" + status + '\'' +
                ", valor=" + valor +
                '}';
    }
}


