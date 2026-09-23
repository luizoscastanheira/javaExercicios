/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javatabuada;


// importações
import java.util.Scanner;


/**
 *
 * @author operador
 */
public class JavaTabuada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Tabudada - usuário entracom um número e é gerada a tabuadade 1 a 10
        
        System.out.println("*** Bem vindo à nossa tabuda eletrônica ***");
        
        var entrada = new Scanner(System.in);
                
        // Entrada de dados
        System.out.println("Digite um número de 1 a 10:");
        int numeroDigitado = entrada.nextInt();
        
        entrada.close();
        
        // Processamento dos dados e exibição dos dados
        System.out.println("A tabuada de " + numeroDigitado + " é:");
        for(int i = 1; i <= 10; i++){
            var resultado = numeroDigitado * i;
            System.out.printf("... %s X %s = %s. \n", numeroDigitado, i, resultado);
        }
        
        // Finalização do programa
        System.out.println("*** Obrigado por usar o programa ***");
        
    }
    
}
