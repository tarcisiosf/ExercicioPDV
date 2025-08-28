package br.com.aula.contratos;

import java.math.BigDecimal;
import br.com.aula.pedido.Pagamento;

public interface Pagavel {
    BigDecimal getValorTotal();
    void registrarPagamento(Pagamento pagamento);
    boolean isPago();
}
