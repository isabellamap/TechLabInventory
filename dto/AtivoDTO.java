package dto;

import java.time.LocalDate;
import model.AtivoTI;

// DTO responsável por transportar os dados de um ativo.
public class AtivoDTO {

    private int id;
    private String codigoPatrimonio;
    private String modelo;
    private LocalDate dataAquisicao;
    private String status;
    private double valor;
    private String tipo;

    // Construtor que recebe um ativo e copia seus dados.
    public AtivoDTO(AtivoTI ativo) {

        this.id = ativo.getId();
        this.codigoPatrimonio = ativo.getCodigoPatrimonio();
        this.modelo = ativo.getModelo();
        this.dataAquisicao = ativo.getDataAquisicao();
        this.status = ativo.getStatus();
        this.valor = ativo.getValor();

        // Identifica o tipo do equipamento.
        this.tipo = ativo.getClass().getSimpleName();
    }

    public int getId() {
        return id;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getModelo() {
        return modelo;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public String getStatus() {
        return status;
    }

    public double getValor() {
        return valor;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return "AtivoDTO{" +
                "id=" + id +
                ", patrimonio='" + codigoPatrimonio + '\'' +
                ", modelo='" + modelo + '\'' +
                ", dataAquisicao=" + dataAquisicao +
                ", status='" + status + '\'' +
                ", valor=" + valor +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
