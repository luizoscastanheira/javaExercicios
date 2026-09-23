/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaparimpar;

// importações
import java.util.Scanner;

/**
 *
 * @author operador
 */
public class JavaParImpar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // criando um objeto scanner
        var entrada = new Scanner(System.in);
        
        System.out.println("*** Bem vindo ao calculador de Par ou Impar ***");
        
        // Entrada de dados
        System.out.println("Entre com o primeiro número: ");
        int primeiroNumero = entrada.nextInt();
        System.out.println("Agora entre com um segundo número MAS ele deveser MAIOR do que o primeiro:");
        int segundoNumero = entrada.nextInt();
        System.out.println("Digite P se deseja verificar os números pares e I se deseja verificar os Ímpares:");
        String parOuImpar = entrada.next();
        
        // fechando o scanner
        entrada.close();
        
        // processando
        String tipo = "";
        if(parOuImpar.toUpperCase().equals("I")){
            tipo = "Ímpar";
        } else {
            tipo = "Par";
        }
        
        
        System.out.printf("Vamos lá! seu primeiro número é %s, o segundo número é %s e você quer ver os números do tipo %s. \n\n", primeiroNumero, segundoNumero, tipo);
        
        // Calculando
        // primeiro um laço para percorrer os range de números
        for(var i = primeiroNumero; i <= segundoNumero; i++){
            //System.out.println(i);
            if(tipo.equals("Par") && i % 2 == 0){
                System.out.printf("O número %s é PAR. \n", i);
            } else if(tipo.equals("Ímpar") && i % 2 != 0) {
                System.out.printf("O número %s é ÍMPAR. \n", i);
            }
        }
        
    }
    
}
