package br.com.aula.pedido;

import java.time.LocalDateTime;

public class AprovacaoPedido {
    private Long id;
    private LocalDateTime data = LocalDateTime.now();
    private Boolean aprovado;
    private String observacao;
    private Long supervisorId;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getData() {
        return data;
    }
    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public Boolean getAprovado() {
        return aprovado;
    }
    public void setAprovado(Boolean aprovado) {
        this.aprovado = aprovado;
    }

    public String getObservacao() {
        return observacao;
    }
    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Long getSupervisorId() {
        return supervisorId;
    }
    public void setSupervisorId(Long supervisorId) {
        this.supervisorId = supervisorId;
    }
}
