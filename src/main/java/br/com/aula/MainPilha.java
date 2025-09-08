package br.com.aula;

import br.com.aula.pedido.ItemPedido;
import br.com.aula.pedido.Pedido;

import java.math.BigDecimal;


public class MainPilha {
    public static void main(String[] args) {
        PilhaEncadeada<Pedido> historico = new PilhaEncadeada<>();

        // Cria 3 pedidos
        Pedido p1 = novoPedido(101L, 9001L, 1L);
        historico.empilhar(p1);

        Pedido p2 = novoPedido(102L, 9002L, 10L);
        historico.empilhar(p2);

        Pedido p3 = novoPedido(103L, 9003L, 20L);
        historico.empilhar(p3);

        System.out.println("Histórico inicial (topo é o último):");
        System.out.println(historico);

        // Consulta topo
        System.out.println("\nÚltimo pedido (topo): " + historico.topo());

        // Desfaz/cancela o último (pop)
        Pedido cancelado = historico.desempilhar();
        System.out.println("\nPedido cancelado (desempilhado): " + cancelado);

        System.out.println("\nHistórico após 1 cancelamento:");
        System.out.println(historico);

        // Cancela mais um
        Pedido cancelado2 = historico.desempilhar();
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
