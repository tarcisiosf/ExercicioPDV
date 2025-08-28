package br.com.aula.pedido;

import java.math.BigDecimal;

public class ItemPedido {
    private Long id;
    private Long produtoId;
    private Integer quantidade;
    private BigDecimal valorUnitario;
    private BigDecimal subtotal;

    public ItemPedido() { }

    public ItemPedido(Long produtoId, Integer quantidade, BigDecimal valorUnitario) {
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        recalcular();
    }

    public void recalcular() {
        if (quantidade == null || valorUnitario == null) {
            subtotal = BigDecimal.ZERO;
        } else {
            subtotal = valorUnitario.multiply(BigDecimal.valueOf(quantidade));
        }
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getProdutoId() {
        return produtoId;
    }
    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade; recalcular();
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }
    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario; recalcular();
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }
    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
