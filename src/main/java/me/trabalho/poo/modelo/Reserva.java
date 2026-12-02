package me.trabalho.poo.modelo;

import me.trabalho.poo.execao.ReservaConflitanteException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Reserva extends Conta {

    public static Map<Integer, Reserva> Reservas = new HashMap<>();

    private int codigo;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String status;

    private Conta conta;

    public Reserva(int codigo) {
        super(codigo);
        try {
            if (Reservas.containsKey(codigo)) {
                throw new ReservaConflitanteException();
            } else {
                Reservas.put(codigo, this);
                this.codigo = codigo;
                this.conta = new Conta(this.codigo);
                this.checkIn = LocalDateTime.now();
                this.status = "Ativo!";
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

    public LocalDateTime getCheckIn() {
        return this.checkIn;
    }

    public LocalDateTime getCheckOut() {
        return this.checkOut;
    }
}
