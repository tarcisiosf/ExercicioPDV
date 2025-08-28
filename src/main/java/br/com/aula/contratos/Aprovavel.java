package br.com.aula.contratos;

public interface Aprovavel {
    boolean precisaAprovacao();
    void solicitarAprovacao();
    void aprovar(String observacao);
    void reprovar(String observacao);
}

