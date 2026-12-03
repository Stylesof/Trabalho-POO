package me.trabalho.poo.modelo;

import me.trabalho.poo.execao.ContaFechadaException;

public class Conta extends Consumo {

    private int codigo;
    private double valorTotal;
    private boolean fechada = false;

    public Conta(int codigo) {
        this.codigo = codigo;
        this.valorTotal = 0.0d;
    }

    public Conta(String descricao, double valor) {
        super(descricao, valor);
        this.valorTotal = 0.0d;
    }

    public void consumir(Consumo consumo) {
        try {
            if (!fechada) {
                valorTotal += consumo.calcularValor();
            } else {
                throw new ContaFechadaException();
            }
        } catch (ContaFechadaException cf) {
            System.out.println(cf.getMessage());
        }
    }


    public double calcularTotal() {
        return valorTotal;
    }

    public void fecharConta() {
        try {
            if (!fechada) {
                fechada = true;
            } else {
                throw new ContaFechadaException();
            }
        } catch (ContaFechadaException cf) {
            System.out.println(cf.getMessage());
        }
    }

    public void setValorTotal(double valor) {
        this.valorTotal = valor;
    }

    public String getDados() {
        return Double.toString(this.calcularTotal());
    }

}
