package model;

import java.time.LocalDateTime;

// Representa um chamado de suporte técnico.
public class ChamadoSuporte implements INotificavel {

    private int id;
    private String titulo;
    private String descricao;
    private String prioridade;
    private LocalDateTime dataAbertura;
    private String status;
    private AtivoTI ativoRelacionado;

    // Construtor vazio.
    public ChamadoSuporte() {
        this.dataAbertura = LocalDateTime.now();
        this.status = "ABERTO";
        this.titulo = "Chamado de suporte";
        this.prioridade = "MEDIA";
    }

    // Construtor antigo: mantido para compatibilidade.
    public ChamadoSuporte(int id, String descricao, String status, AtivoTI ativo) {
        setId(id);
        setTitulo("Chamado de suporte");
        setDescricao(descricao);
        setPrioridade("MEDIA");
        setDataAbertura(LocalDateTime.now());
        setStatus(status);
        setAtivoRelacionado(ativo);
    }

    // Construtor completo com os novos atributos.
    public ChamadoSuporte(int id, String titulo, String descricao,
                          String prioridade, LocalDateTime dataAbertura,
                          String status, AtivoTI ativoRelacionado) {
        setId(id);
        setTitulo(titulo);
        setDescricao(descricao);
        setPrioridade(prioridade);
        setDataAbertura(dataAbertura);
        setStatus(status);
        setAtivoRelacionado(ativoRelacionado);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("O ID não pode ser negativo.");
        }
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode ficar vazio.");
        }
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("A descrição não pode ficar vazia.");
        }
        this.descricao = descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        if (prioridade == null ||
                !(prioridade.equals("BAIXA") ||
                  prioridade.equals("MEDIA") ||
                  prioridade.equals("ALTA"))) {
            throw new IllegalArgumentException(
                    "Prioridade inválida! Utilize BAIXA, MEDIA ou ALTA."
            );
        }
        this.prioridade = prioridade;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        if (dataAbertura == null) {
            throw new IllegalArgumentException(
                    "A data de abertura não pode ser nula."
            );
        }

        if (dataAbertura.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "A data de abertura não pode ser futura."
            );
        }

        this.dataAbertura = dataAbertura;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null ||
                !(status.equals("ABERTO") ||
                  status.equals("EM_ANDAMENTO") ||
                  status.equals("RESOLVIDO") ||
                  status.equals("FECHADO"))) {
            throw new IllegalArgumentException(
                    "Status inválido! Utilize ABERTO, EM_ANDAMENTO, RESOLVIDO ou FECHADO."
            );
        }
        this.status = status;
    }

    public AtivoTI getAtivoRelacionado() {
        return ativoRelacionado;
    }

    public void setAtivoRelacionado(AtivoTI ativoRelacionado) {
        this.ativoRelacionado = ativoRelacionado;
    }

    // Métodos antigos mantidos para compatibilidade com DAO e Main.
    public AtivoTI getAtivo() {
        return ativoRelacionado;
    }

    public void setAtivo(AtivoTI ativo) {
        this.ativoRelacionado = ativo;
    }

    // Implementação da interface INotificavel.
    @Override
    public void enviarNotificacao(String mensagem) {
        System.out.println("NOTIFICAÇÃO DO CHAMADO: " + mensagem);
    }

    @Override
    public String toString() {
        return "ChamadoSuporte{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", prioridade='" + prioridade + '\'' +
                ", dataAbertura=" + dataAbertura +
                ", status='" + status + '\'' +
                ", ativoRelacionado=" +
                (ativoRelacionado != null
                        ? ativoRelacionado.getModelo()
                        : "Nenhum ativo associado") +
                '}';
    }
}



