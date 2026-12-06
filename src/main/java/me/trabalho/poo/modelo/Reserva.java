package me.trabalho.poo.modelo;

import me.trabalho.poo.execao.ReservaConflitanteException;
import me.trabalho.poo.modelo.acomodacao.Acomodacao;

import java.time.LocalDateTime;
import java.util.*;

public class Reserva extends Conta {

    public static Map<Integer, Reserva> Reservas = new HashMap<>();

    private int codigo;
    private Hospede HospedeResponsavel;
    private String status;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;

    private Conta conta;

    private Acomodacao Acomodacao;
    private List<Hospede> Hospedes;

    public Reserva(int codigo, Hospede hospedeResponsavel, Acomodacao acomodacao) {
        super(codigo);
        try {
            if (Reservas.containsKey(codigo)) {
                throw new ReservaConflitanteException();
            } else {
                Reservas.put(codigo, this);
                this.codigo = codigo;
                this.HospedeResponsavel = hospedeResponsavel;
                this.status = "Ativo!";
                this.conta = new Conta(this.codigo);
                this.checkIn = LocalDateTime.now();
                this.Acomodacao = acomodacao;
                this.Hospedes = new ArrayList<>(acomodacao.getCapacidade());
                this.Hospedes.add(this.HospedeResponsavel);

                this.getConta().consumir(new Consumo("Diaria", this.getAcomodacao().getValorDiaria()));
            }
        } catch (ReservaConflitanteException rc) {
            System.out.println(rc.getMessage());
        }
    }

    public void fecharReserva() {
        this.status = "Nao ativo!";
        this.checkOut = LocalDateTime.now();
        Reservas.remove(codigo);

        this.fecharConta();
    }

    public void setStatus(boolean status) {
        if (status) {
            this.status = "Ativo!";
        } else {
            this.status = "Desativado!";
        }
    }

    public String getStatus() {
        return this.status;
    }

    public Conta getConta() {
        return this.conta;
    }

    public void setCheckIn(String day, String month, String year, String hour, String minute, String second) {
        this.checkIn =
                LocalDateTime.of(
                        Integer.parseInt(year),
                        Integer.parseInt(month),
                        Integer.parseInt(day),
                        Integer.parseInt(hour),
                        Integer.parseInt(minute),
                        Integer.parseInt(second)
                );
    }

    public void setCheckOut(String day, String month, String year, String hour, String minute, String second) {
        if (!Objects.equals(month, "0")) {
            this.checkOut =
                    LocalDateTime.of(
                            Integer.parseInt(year),
                            Integer.parseInt(month),
                            Integer.parseInt(day),
                            Integer.parseInt(hour),
                            Integer.parseInt(minute),
                            Integer.parseInt(second)
                    );
        }
    }

    public int getCodigo() {
        return this.codigo;
    }

    public Hospede getHospedeResponsavel() { return this.HospedeResponsavel; }

    public LocalDateTime getCheckIn() {
        return this.checkIn;
    }

    public LocalDateTime getCheckOut() {
        return this.checkOut;
    }

    private String toStringLocalDateTime(LocalDateTime localDateTime) {
        if (localDateTime == null) return "0,0,0,0,0,0";
        return
                localDateTime.getDayOfMonth() + "," +
                localDateTime.getMonthValue() + "," +
                localDateTime.getYear()       + "," +

                localDateTime.getHour()       + "," +
                localDateTime.getMinute()     + "," +
                localDateTime.getSecond();
    }

    public Acomodacao getAcomodacao() {
        return this.Acomodacao;
    }

    public String getDados() {
        return
                this.getCodigo()                            + "," +
                this.HospedeResponsavel.getNome()           + "," +
                Objects.equals(this.status, "Ativo!")    + "," +
                this.conta.getDados()                       + "," +
                this.getAcomodacao().getClass().getSimpleName()   + "," +
                this.getAcomodacao().getCapacidade()        + "," +
                toStringLocalDateTime(checkIn)              + "," +
                toStringLocalDateTime(checkOut);
    }

    public String[] getDadosFormatados() {
        String[] dados = this.getDados().split(",");

        String dia, mes, ano, hora, min, sec, dia2, mes2, ano2, hora2, min2, sec2;
        dia = String.format("%02d", Integer.parseInt(dados[6]));
        mes = String.format("%02d", Integer.parseInt(dados[7]));
        ano = String.format("%02d", Integer.parseInt(dados[8]));

        hora = String.format("%02d", Integer.parseInt(dados[9]));
        min = String.format("%02d", Integer.parseInt(dados[10]));
        sec = String.format("%02d", Integer.parseInt(dados[11]));


        dia2 = String.format("%02d", Integer.parseInt(dados[12]));
        mes2 = String.format("%02d", Integer.parseInt(dados[13]));
        ano2 = String.format("%02d", Integer.parseInt(dados[14]));

        hora2 = String.format("%02d", Integer.parseInt(dados[15]));
        min2 = String.format("%02d", Integer.parseInt(dados[16]));
        sec2 = String.format("%02d", Integer.parseInt(dados[17]));

        return new String[]{
                dados[0],
                dados[1],
                this.getStatus(),
                "R$ " + dados[3],
                dados[4],
                dados[5],
                dia + "/" + mes + "/" + ano + " : " + hora + ":" + min + ":" + sec,
                dia2 + "/" + mes2 + "/" + ano2 + " : " + hora2 + ":" + min2 + ":" + sec2,
        };
    }
}
