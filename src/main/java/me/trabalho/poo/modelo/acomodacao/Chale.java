package me.trabalho.poo.modelo.acomodacao;

public class Chale extends Acomodacao {

    private boolean possuiCozinha;

    public Chale(int codigo, String identificacao, int capacidade, double valorDiaria) {
        super(codigo, identificacao, capacidade, valorDiaria);
    }

    public Chale(int codigo) {
        super(codigo, "", 3, 120);
    }

    @Override
    public double calcularValor() {
        return super.calcularValor();
    }
}
