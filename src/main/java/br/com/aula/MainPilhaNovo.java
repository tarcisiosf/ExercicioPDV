package br.com.aula;

import br.com.aula.pedido.ItemPedido;
import br.com.aula.pedido.Pedido;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.Deque;

public class MainPilhaNovo {
    public static void main(String[] args) {

        Deque<Pedido> historico = new ArrayDeque<>();

        Pedido p1 = novoPedido(101L, 9001L, 1L);
        historico.push(p1);

        Pedido p2 = novoPedido(102L, 9002L, 10L);
        historico.push(p2);

        Pedido p3 = novoPedido(103L, 9003L, 20L);
        historico.push(p3);

        System.out.println("Histórico inicial (topo é o primeiro da lista):");
        System.out.println(historico);


        System.out.println("\nÚltimo pedido (topo): " + historico.peek());


        Pedido cancelado = historico.pop();
        System.out.println("\nPedido cancelado (desempilhado): " + cancelado);

        System.out.println("\nHistórico após 1 cancelamento:");
        System.out.println(historico);

        Pedido cancelado2 = historico.pop();
        System.out.println("\nSegundo cancelamento: " + cancelado2);

        System.out.println("\nHistórico final:");
        System.out.println(historico);
    }

    private static Pedido novoPedido(Long clienteId, Long vendedorId, Long seqProdutoInicial) {
        Pedido pedido = new Pedido();
        pedido.setClienteId(clienteId);
        pedido.setVendedorId(vendedorId);
        long pid = seqProdutoInicial;
        pedido.adicionarItem(new ItemPedido(pid++, 1, new BigDecimal("12.00")));
        pedido.adicionarItem(new ItemPedido(pid++, 2, new BigDecimal("7.50")));
        return pedido;
    }
}