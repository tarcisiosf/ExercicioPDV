package br.com.aula;

public class Cliente {
    private Long id;
    private String nome;
    private String cpf;

    public Cliente(Long id, String nome, String cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }

    @Override
    public String toString() {
        return nome + " (id=" + id + ", cpf=" + cpf + ")";
    }
}
