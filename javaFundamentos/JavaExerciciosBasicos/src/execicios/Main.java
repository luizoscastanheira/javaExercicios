/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package execicios;

import java.util.Scanner; // importando o scanner de teclado
import java.time.Year; // importando um classe direapra capturar o ano

/**
 *
 * @author operador
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        //Exercicio1 - solicitar nome, ano de nascimento e retornar a idade
        System.out.println(" *** Teste de Idade *** ");

        // variável para capturar o ano atual
        int anoAtual = Year.now().getValue();

        var entrada = new Scanner(System.in);

        System.out.println("Informe seu nome, por favor: ");
        String nome = entrada.next();

        System.out.println("Agora informe seu ano de nascimento: ");
        int anoNascimento = entrada.nextInt();

        //entrada.close();

        // calculando a idade
        int idade = anoAtual - anoNascimento;

        System.out.printf("Olá %s, você tem %s anos. \n\n", nome, idade);
        
        /*
        Exercicio 2 - receber um lado do quadradoe calcular sua area e exibir na tela
        formula: area = lado * lado
        */
        
        System.out.println("Vamos para mais um exercicio!");
                       
        System.out.println("Informe o lado do quadrado para calcular a área: ");
        float lado = entrada.nextFloat();
        
        //entrada.close();
        
        float areaDoQuadrado = lado * lado;
        
        System.out.println("A área do quadrado é: " + areaDoQuadrado);
        System.out.println();
        
        /*
        Exercicio 3 - receber a base e a altura de um retangulo, calcular a area e exibir na tela
        formula: area = base * altura
        */
        
        System.out.println("Exercicio 3");
        System.out.println("Informe a base do retângulo: ");
        float baseRetangulo = entrada.nextFloat();
        
        System.out.println("Agora informe a altura do retangulo: ");
        float alturaRetangulo = entrada.nextFloat();
        
        //entrada.close();
        
        float areaDoRetangulo = baseRetangulo * alturaRetangulo;
        
        System.out.printf("O retângulo cuja base é de %s e a altura é de %s tem uma área de %s.\n\n ", baseRetangulo, alturaRetangulo, areaDoRetangulo);
        
        
        /*
        exercico 4 - receba o nome e a idade de duas pessoas e imprima na tela a
        difeenca de idade entre elas
        
        */
        
        System.out.println("Agora vamos ver a diferença de idade entre as pessoas!!!");
        
        System.out.println("Digite o primeiro nome: ");
        String primeiroNome = entrada.next();
        
        System.out.println("Digite sua idade: ");
        int idadePrimeiroNome = entrada.nextInt();
        
        System.out.println("Digite o segundo nome: ");
        String segundoNome = entrada.next();
        
        System.out.println("Agora digite a idade do segundo nome: ");
        int idadeSegundoNome = entrada.nextInt();
        
        entrada.close();
        
        int diferencaDeIdade = idadePrimeiroNome - idadeSegundoNome;
        
        System.out.println("Você tem " + diferencaDeIdade + " de diferença de idade.");
        
        
        
    }

}
