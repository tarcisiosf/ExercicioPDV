package br.com.aula.pedido;

import br.com.aula.contratos.Aprovavel;
import br.com.aula.contratos.Pagavel;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido implements Pagavel, Aprovavel {
    private Long id;
    private LocalDateTime dataHora = LocalDateTime.now();
    private StatusPedido status = StatusPedido.ABERTO;
    private boolean precisaAprovacao;

    private Long clienteId;
    private Long vendedorId;

    private final List<ItemPedido> itens = new ArrayList<>();
    private final List<Pagamento> pagamentos = new ArrayList<>();
    private final List<AprovacaoPedido> aprovacoes = new ArrayList<>();

    public void adicionarItem(Long produtoId, int qtd, BigDecimal valorUnitario) {
        ItemPedido it = new ItemPedido(produtoId, qtd, valorUnitario);
        itens.add(it);
    }

    @Override
    public BigDecimal getValorTotal() {
        return itens.stream()
                .map(ItemPedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public void registrarPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
        if (isPago()) status = StatusPedido.PAGO;
    }

    @Override
    public boolean isPago() {
        BigDecimal totalPago = pagamentos.stream()
                .map(Pagamento::getValorPago)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return totalPago.compareTo(getValorTotal()) >= 0 && status != StatusPedido.CANCELADO;
    }

    @Override
    public boolean precisaAprovacao() { return precisaAprovacao; }

    public void setPrecisaAprovacao(boolean precisa) {
        this.precisaAprovacao = precisa;
    }

    @Override
    public void solicitarAprovacao() {
        if (precisaAprovacao) {
            status = StatusPedido.AGUARDA_APROVACAO;
        }
    }

    @Override
    public void aprovar(String observacao) {
        status = StatusPedido.APROVADO;
        AprovacaoPedido ap = new AprovacaoPedido();
        ap.setAprovado(true);
        ap.setObservacao(observacao);
        aprovacoes.add(ap);
    }

    @Override
    public void reprovar(String observacao) {
        status = StatusPedido.REPROVADO;
        AprovacaoPedido ap = new AprovacaoPedido();
        ap.setAprovado(false);
        ap.setObservacao(observacao);
        aprovacoes.add(ap);
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusPedido getStatus() {
        return status;
    }
    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public Long getClienteId() {
        return clienteId;
    }
    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getVendedorId() {
        return vendedorId;
    }
    public void setVendedorId(Long vendedorId) {
        this.vendedorId = vendedorId;
    }

    public List<ItemPedido> getItens() { return Collections.unmodifiableList(itens); }
    public List<Pagamento> getPagamentos() { return Collections.unmodifiableList(pagamentos); }
    public List<AprovacaoPedido> getAprovacoes() { return Collections.unmodifiableList(aprovacoes); }

    public void adicionarItem(ItemPedido itemPedido) {
    }
}

