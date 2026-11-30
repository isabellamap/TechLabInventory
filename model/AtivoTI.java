package model;

import java.time.LocalDate;

// Classe abstrata: não pode ser instanciada diretamente.
public abstract class AtivoTI {

    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private LocalDate dataAquisicao;
    private String status;

    // Mantido para compatibilidade com o banco atual.
    private double valor;

    public AtivoTI() {
    }

    public AtivoTI(int id, String modelo, String codigoPatrimonio, double valor) {
        this.id = id;
        this.modelo = modelo;
        this.codigoPatrimonio = codigoPatrimonio;
        this.valor = valor;
        this.dataAquisicao = LocalDate.now();
        this.status = "ATIVO";
    }

    public AtivoTI(int id, String codigoPatrimonio, String modelo,
                   LocalDate dataAquisicao, String status, double valor) {
        this.id = id;
        this.codigoPatrimonio = codigoPatrimonio;
        this.modelo = modelo;
        this.dataAquisicao = dataAquisicao;
        this.status = status;
        this.valor = valor;
    }

    // Cada equipamento calcula seu próprio custo de manutenção.
    public abstract double calcularCustoManutencaoMensal();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public void setCodigoPatrimonio(String codigoPatrimonio) {
        this.codigoPatrimonio = codigoPatrimonio;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Métodos de compatibilidade com a versão anterior do projeto.
    public String getNome() {
        return modelo;
    }

    public void setNome(String nome) {
        this.modelo = nome;
    }

    public String getPatrimonio() {
        return codigoPatrimonio;
    }

    public void setPatrimonio(String patrimonio) {
        this.codigoPatrimonio = patrimonio;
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
