/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author operador
 */

import java.util.Scanner;


public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Relógio Mundial
        System.out.println(" ***** Bem vindo ao Relógio Mundial ***** ");
        System.out.println();
        System.out.println("No momento são " + "No Brasil");
        System.out.println(" O que você deseja fazer? ");
        
        BRLClock clockBrasil = new BRLClock();
        
        System.out.println("A hora completa é: " + clockBrasil.retornarHoraCompleta());
        
    }

}
