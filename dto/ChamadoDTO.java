package dto;

import java.time.LocalDateTime;
import model.ChamadoSuporte;

// DTO responsável por transportar os dados de um chamado.
public class ChamadoDTO {

    private int id;
    private String titulo;
    private String descricao;
    private String prioridade;
    private LocalDateTime dataAbertura;
    private String status;
    private int ativoId;
    private String ativoModelo;

    // Construtor que recebe um chamado e copia seus dados.
    public ChamadoDTO(ChamadoSuporte chamado) {

        this.id = chamado.getId();
        this.titulo = chamado.getTitulo();
        this.descricao = chamado.getDescricao();
        this.prioridade = chamado.getPrioridade();
        this.dataAbertura = chamado.getDataAbertura();
        this.status = chamado.getStatus();

        // Copia os dados do ativo relacionado.
        if (chamado.getAtivoRelacionado() != null) {
            this.ativoId = chamado.getAtivoRelacionado().getId();
            this.ativoModelo = chamado.getAtivoRelacionado().getModelo();
        }
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public String getStatus() {
        return status;
    }

    public int getAtivoId() {
        return ativoId;
    }

    public String getAtivoModelo() {
        return ativoModelo;
    }

    @Override
    public String toString() {
        return "ChamadoDTO{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", prioridade='" + prioridade + '\'' +
                ", dataAbertura=" + dataAbertura +
                ", status='" + status + '\'' +
                ", ativoId=" + ativoId +
                ", ativoModelo='" + ativoModelo + '\'' +
                '}';
    }
}
