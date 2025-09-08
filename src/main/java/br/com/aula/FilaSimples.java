package br.com.aula;

import java.util.NoSuchElementException;

public class FilaSimples<T> {
    private final Object[] dados;
    private int inicio = 0;
    private int fim = 0;
    private int tamanho = 0;

    public FilaSimples(int capacidade) {
        if (capacidade <= 0) throw new IllegalArgumentException("capacidade deve ser > 0");
        this.dados = new Object[capacidade];
    }

    public boolean estaVazia() { return tamanho == 0; }
    public boolean estaCheia() { return tamanho == dados.length; }
    public int tamanho() { return tamanho; }
    public int capacidade() { return dados.length; }

    public void enfileirar(T valor) {
        if (estaCheia()) throw new IllegalStateException("Fila cheia");
        dados[fim] = valor;
        fim = (fim + 1) % dados.length;
        tamanho++;
    }

    @SuppressWarnings("unchecked")
    public T desenfileirar() {
        if (estaVazia()) throw new NoSuchElementException("Fila vazia");
        T valor = (T) dados[inicio];
        dados[inicio] = null;
        inicio = (inicio + 1) % dados.length;
        tamanho--;
        return valor;
    }

    @SuppressWarnings("unchecked")
    public T espia() {
        if (estaVazia()) throw new NoSuchElementException("Fila vazia");
        return (T) dados[inicio];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Fila[");
        for (int i = 0; i < tamanho; i++) {
            int idx = (inicio + i) % dados.length;
            sb.append(dados[idx]);
            if (i < tamanho - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
