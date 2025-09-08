package br.com.aula;

import java.util.NoSuchElementException;


public class PilhaEncadeada<T> {

    private static class No<E> {
        E valor;
        No<E> prox;
        No(E v, No<E> p) { valor = v; prox = p; }
    }

    private No<T> topo;
    private int tamanho;

    public boolean estaVazia() { return topo == null; }
    public int tamanho() { return tamanho; }

    public void empilhar(T valor) {
        topo = new No<>(valor, topo);
        tamanho++;
    }

    public T topo() {
        if (estaVazia()) throw new NoSuchElementException("Pilha vazia");
        return topo.valor;
    }

    public T desempilhar() {
        if (estaVazia()) throw new NoSuchElementException("Pilha vazia");
        T v = topo.valor;
        topo = topo.prox;
        tamanho--;
        return v;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Pilha[topo -> ");
        No<T> n = topo;
        while (n != null) {
            sb.append(n.valor);
            n = n.prox;
            if (n != null) sb.append(" -> ");
        }
        sb.append("]");
        return sb.toString();
    }
}
