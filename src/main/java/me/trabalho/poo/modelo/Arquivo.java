package me.trabalho.poo.modelo;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;

public class Arquivo {

    private static final String ARQUIVO = "reservas.csv";

    // [codigo] | [status] | [valorTotal] | [checkin [dia/mes/ano] [hora/min/sec]] | [checkout [dia] [ano] [hora]]
    public static void lerArquivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] dado = linha.split(",");

                Reserva res = new Reserva(Integer.parseInt(dado[0]), new Hospede(dado[1]));
                res.setStatus(Boolean.parseBoolean(dado[2]));
                res.getConta().setValorTotal(Double.parseDouble(dado[3]));

                res.setCheckIn(
                        dado[4], dado[5], dado[6], // date
                        dado[7], dado[8], dado[9]  // time
                );

                res.setCheckOut(
                        dado[10], dado[11], dado[12], // date
                        dado[13], dado[14], dado[15] // time
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void escreverArquivo() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO, StandardCharsets.UTF_8))) {
            for (Reserva res : Reserva.Reservas.values()) {
                writer.println(res.getDados());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
