package br.com.aula.pedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pagamento {
    private Long id;
    private BigDecimal valorPago;
    private LocalDateTime dataPagamento;
    private TipoPagamento tipo;
    private String transacaoRef;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }
    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }
    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public TipoPagamento getTipo() {
        return tipo;
    }
    public void setTipo(TipoPagamento tipo) {
        this.tipo = tipo;
    }

    public String getTransacaoRef() {
        return transacaoRef;
    }
    public void setTransacaoRef(String transacaoRef) {
        this.transacaoRef = transacaoRef;
    }
}
