package me.trabalho.poo.modelo;

public class Hospede {

    private int codigo;
    private String nome;
    private String documento;
    private String telefone;

    public Hospede(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }
}
