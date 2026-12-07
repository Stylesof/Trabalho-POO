package me.trabalho.poo.modelo;

import me.trabalho.poo.modelo.acomodacao.Acomodacao;
import me.trabalho.poo.modelo.acomodacao.Chale;
import me.trabalho.poo.modelo.acomodacao.QuartoStandard;
import me.trabalho.poo.modelo.acomodacao.Suite;

import javax.swing.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class Arquivo {

    private static final String RESERVAS_CSV = "reservas.csv";
    private static final String ACOMODACAO_CSV = "acomodacao.csv";

    // [codigo] | [status] | [valorTotal] | [checkin [dia/mes/ano] [hora/min/sec]] | [checkout [dia] [ano] [hora]]
    public static void carregarReservas() {
        try (BufferedReader br = new BufferedReader(new FileReader(RESERVAS_CSV))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] dado = linha.split(",");
                if (dado.length != 18) {
                    salvarReservas();
                    break;
                }

                Reserva res = new Reserva(Integer.parseInt(dado[0]), new Hospede(dado[1]), carregarAcomodacao(Integer.parseInt(dado[0])));
                res.setStatus(Boolean.parseBoolean(dado[2]));
                res.getConta().setValorTotal(Double.parseDouble(dado[3]));

                res.setCheckIn(
                        dado[6], dado[7], dado[8], // date
                        dado[9], dado[10], dado[11]  // time
                );

                res.setCheckOut(
                        dado[12], dado[13], dado[14], // date
                        dado[15], dado[16], dado[17] // time
                );
            }
        } catch (FileNotFoundException fnf) {
            File file = new File(RESERVAS_CSV);
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void salvarReservas() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(RESERVAS_CSV, StandardCharsets.UTF_8))) {
            for (Reserva res : Reserva.Reservas.values()) {
                writer.println(res.getDados());
            }
            salvarAcomodacao();
        } catch (FileNotFoundException fnf) {
            criarArquivo(new File(ACOMODACAO_CSV));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // eh garantido pelo salvarReservas/carregarReservas q n ira ter um codigo de acomodacao repetido ou faltando
    private static Acomodacao carregarAcomodacao(int codigo) {
        try (BufferedReader br = new BufferedReader(new FileReader(ACOMODACAO_CSV))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");
                if (Integer.parseInt(dados[0]) == codigo) {
                    if (dados[1].equals(Chale.class.getSimpleName())) {
                        return new Chale(Integer.parseInt(dados[0]), "", Integer.parseInt(dados[2]), Double.parseDouble(dados[3]));
                    } else if (dados[1].equals(QuartoStandard.class.getSimpleName())) {
                        return new QuartoStandard(Integer.parseInt(dados[0]), "", Integer.parseInt(dados[2]), Double.parseDouble(dados[3]));
                    } else if (dados[1].equals(Suite.class.getSimpleName())) {
                        return new Suite(Integer.parseInt(dados[0]), "", Integer.parseInt(dados[2]), Double.parseDouble(dados[3]));
                    }
                }
            }
        } catch (FileNotFoundException fnf) {
            criarArquivo(new File(ACOMODACAO_CSV));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    private static void salvarAcomodacao() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ACOMODACAO_CSV, StandardCharsets.UTF_8))) {
            System.out.println("tentando salvar a acomodo");
            for (Reserva res : Reserva.Reservas.values()) {
                writer.println(res.getAcomodacao().getDados());
            }
        } catch (FileNotFoundException fnf) {
            criarArquivo(new File(ACOMODACAO_CSV));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void criarArquivo(File file) {
        try {
            file.createNewFile();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
