package me.trabalho.poo.modelo;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;

public class Arquivo {

    private static final String ARQUIVO = "reservas.poo";

    // [codigo] | [status] | [valorTotal] | [checkin [dia] [ano] [hora]] | [checkout [dia] [ano] [hora]]
    public static void lerArquivo() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                String dado = linha;
                Reserva res = new Reserva(Integer.parseInt(dado));
                dado = br.readLine();
                res.setStatus(Boolean.parseBoolean(dado));
                dado = br.readLine();
                res.getConta().setValorTotal(Double.parseDouble(dado));
                dado = br.readLine();

                String day, month, year, hour, min, sec;
                day = dado;
                month = br.readLine();
                year = br.readLine();
                hour = br.readLine();
                min = br.readLine();
                sec = br.readLine();
                res.setCheckIn(
                        day, month, year, // date
                        hour, min, sec  // time
                );

                day = br.readLine();
                month = br.readLine();
                year = br.readLine();
                hour = br.readLine();
                min = br.readLine();
                sec = br.readLine();

                res.setCheckOut(
                        day, month, year, // date
                        hour, min, sec  // time
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void escreverArquivo() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO, StandardCharsets.UTF_8))) {
            for (Reserva res : Reserva.Reservas.values()) {
                writer.println(res.getCodigo());
                writer.println(Objects.equals(res.getStatus(), "Ativo!"));
                writer.println(res.getConta().calcularTotal());

                writer.println(res.getCheckIn().getDayOfMonth());
                writer.println(res.getCheckIn().getMonthValue());
                writer.println(res.getCheckIn().getYear());
                writer.println(res.getCheckIn().getHour());
                writer.println(res.getCheckIn().getMinute());
                writer.println(res.getCheckIn().getSecond());
                if (res.getCheckOut() == null) {
                    writer.println("0");
                    writer.println("0");
                    writer.println("0");

                    writer.println("0");
                    writer.println("0");
                    writer.println("0");
                } else {
                    writer.println(res.getCheckOut().getDayOfMonth());
                    writer.println(res.getCheckOut().getMonth());
                    writer.println(res.getCheckOut().getYear());
                    writer.println(res.getCheckOut().getHour());
                    writer.println(res.getCheckOut().getMinute());
                    writer.println(res.getCheckOut().getSecond());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
