package me.trabalho.poo.modelo.acomodacao;

public abstract class Acomodacao {

    private final int codigo;
    private final String identificacao;
    private double valorDiaria;
    private final int capacidade;

    public Acomodacao(int codigo, String identificacao, int capacidade, double valorDiaria) {
        this.codigo = codigo;
        this.identificacao = identificacao;
        this.capacidade = capacidade;
        this.valorDiaria = valorDiaria;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public int getCapacidade() {
        return this.capacidade;
    }

    public Double getValorDiaria() {
        return this.valorDiaria;
    }

    public double calcularValor() {
        return valorDiaria;
    }

    public String getDados() {
        return this.getCodigo() + "," + this.getClass().getSimpleName() + "," + this.getCapacidade() + "," + this.getValorDiaria();
    }
}
