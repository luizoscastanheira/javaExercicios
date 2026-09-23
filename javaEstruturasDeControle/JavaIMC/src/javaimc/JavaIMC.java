/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaimc;

import java.util.Scanner;

/**
 *
 * @author operador
 */
public class JavaIMC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // Criando o acesso ao teclado
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("*** Bem vindo o programa de IMC ***");
        
        // Entrada de dados
        System.out.println("Digite seu nome: ");
        String nome = entrada.nextLine();
        
        System.out.println("Por favor, digite sua altura em metros: ");
        float altura = entrada.nextFloat();
        
        System.out.println("Agora digite seu peso em kg: ");
        float peso = entrada.nextFloat();
        
        entrada.close();
        
        System.out.printf("Olá %s, sua altura é %s e seu peso é %s \n", nome, altura, peso);
        
        // processando os dados
        // formula do imc: imc = peso/(altura * altura)
        
        float imc = peso / (altura * altura);
        
        System.out.println("Seu imc é: " + imc + ". Vamos ver o que isso significa:");
        System.out.println("*****");
        System.out.println("****");
        System.out.println("***");
        System.out.println("**");
        System.out.println("*");
        
        // verificando o imc
        
        if(imc <= 18.5){
            System.out.println("Você está abaixo do peso ideal.");
        } else if(imc >= 18.6 && imc <= 24.9){
            System.out.println("Você está no seu peso ideal!");
        } else if (imc >= 25.0 && imc <= 29.9){
            System.out.println("Você está levemente acima do peso ideal.");
        } else if(imc >= 30.0 && imc <= 34.9){
            System.out.println("Você está com Obesidade Grau I.");
        } else if(imc >= 35.0 && imc <= 39.9){
            System.out.println("Você está com Obesidade Grau II (SEVERA).");
        } else if(imc >= 40.0){
            System.out.println("Você está com Obesidade Grau III (MÓRBIDA).");
        }
        
    }
   
}
