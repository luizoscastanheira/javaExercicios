/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.time.OffsetTime;
//import java.time.ZoneOffset;

/**
 *
 * @author operador
 */
// Como os relogios terão que implementar métodos descritos aqui, vamos fazer
// nossa classe Clock ser uma classe Abstrata (Abstract)
public sealed abstract class Clock permits BRLClock, USClock {

    // 1 - Atributos
    private int hour;
    private int minute;
    private int second;

    // 2 - Construtores
    public Clock() {
        OffsetTime horaAtual = OffsetTime.now();
        
        setHour(horaAtual.getHour());
        //this.hour = horaAtual.getHour();
        setMinute(horaAtual.getMinute());
        //this.minute = horaAtual.getMinute();
        setSecond(horaAtual.getSecond());
        //this.second = horaAtual.getSecond();

    }

    // 3 - Getters e Setters
    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {

        if (hour >= 0 && hour <= 23) {
            this.hour = hour;
        } else {
            System.out.println("Hora inválida! Informe um valor entre 0 e 23.");
        }

    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {

        if (minute >= 0 && minute <= 59) {
            this.minute = minute;
        } else {
            System.out.println("Minuto inválido! Informe um valor entre 0 e 59.");
        }

    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {

        if (second >= 0 && second <= 59) {
            this.second = second;
        } else {
            System.out.println("Segundo inválido! Informe um valor entre 0 e 59.");
        }

    }

    // 4 - Métodos
    public abstract String retornarHoraCompleta();

}
