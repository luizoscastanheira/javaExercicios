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
