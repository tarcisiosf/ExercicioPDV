package br.com.aula;

import br.com.aula.pedido.ItemPedido;
import br.com.aula.pedido.Pagamento;
import br.com.aula.pedido.Pedido;
import br.com.aula.pedido.TipoPagamento;

import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.Queue;

public class MainFilaNovo {
    public static void main(String[] args) {
        Queue<Cliente> fila = new LinkedList<>();

        Cliente c1 = new Cliente(101L, "Anna Luiza", "111.111.111-11");
        Cliente c2 = new Cliente(102L, "Tarcísio Santos", "222.222.222-22");
        Cliente c3 = new Cliente(103L, "Pedro Willian", "333.333.333-33");


        fila.add(c1);
        fila.add(c2);
        fila.add(c3);

        System.out.println("Fila inicial: " + fila);

        long vendedorFixo = 9001L;
        long seqProduto = 1L;

        while (!fila.isEmpty()) {
            Cliente cliente = fila.poll();
            System.out.println("\nAtendendo: " + cliente);

            Pedido pedido = new Pedido();
            pedido.setClienteId(cliente.getId());
            pedido.setVendedorId(vendedorFixo);

            pedido.adicionarItem(new ItemPedido(seqProduto++, 1, new BigDecimal("17.90")));
            pedido.adicionarItem(new ItemPedido(seqProduto++, 2, new BigDecimal("5.80")));

            System.out.println("Itens do pedido:");
            for (ItemPedido it : pedido.getItens()) {
                System.out.println("  - produtoId=" + it.getProdutoId()
                        + " qtd=" + it.getQuantidade()
                        + " unit=" + it.getValorUnitario()
                        + " subtotal=" + it.getSubtotal());
            }

            System.out.println("Valor total: R$ " + pedido.getValorTotal());

            Pagamento pg = new Pagamento();
            pg.setValorPago(pedido.getValorTotal());
            pg.setTipo(TipoPagamento.PIX);
            pedido.registrarPagamento(pg);

            System.out.println("Pedido pago? " + pedido.isPago());
        }

        System.out.println("\nFila final: " + fila);
    }
}