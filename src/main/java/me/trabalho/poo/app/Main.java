package me.trabalho.poo.app;

import me.trabalho.poo.app.gui.GUIControladora;
import me.trabalho.poo.modelo.Arquivo;


public class Main {

    public static void main(String[] args) {

        GUIControladora.init();

        Arquivo.carregarReservas();
//
//        for (Reserva res : Reserva.Reservas.values()) {
//            System.out.println(res.getDados());
//        }

//        Reserva res = new Reserva(1);
//        res = new Reserva(2);
//        res = new Reserva(3);
//
//        Arquivo.escreverArquivo();

    }


}
