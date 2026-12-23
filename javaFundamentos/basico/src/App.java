// Importações
import java.util.Scanner;       // Importando o Scanner para ler o teclado
import java.time.Year;          // Impportando a classe que acessa o ano corrente

public class App {
    public static void main(String[] args){
        System.out.println(" *** Exercícios básicos *** ");

        /**
         * Escreva um código que receba o nome e ano de nascimento e imprima na tela
         * a seguinte Mensagem: "Olá Fulano, você tem 'X' anos."
         */

        Scanner entrada = new Scanner(System.in);
        int anoAtual = Year.now().getValue();

        System.out.println("Olá, insira seu nome abaixo");
        String nome = entrada.nextLine();
        System.out.println("Agora digite o seu ano de nascimento:");
        int anoNascimento = entrada.nextInt();

        int idade = anoAtual - anoNascimento;

        System.out.printf("Olá %s, você tem %s anos.\n", nome, idade);

        System.out.println();
        System.out.println(" ** ** ** ");
        System.out.println();
        

        /**
         * Escreva um código que receba o tamanho do lado de um quadrado, calcule sua área
         * e exiba na tela. --- fórmula: área = lado X lado (lado elevado ao quadrado (2)).
         */

        System.out.println("Vamos calcular a área de um QUADRADO! ");
        System.out.println("Insira a medida do lado do quadrado em centímetros (use . ao invés de ,):");
        double lado = entrada.nextDouble();

        double areaQuadrado = Math.pow(lado, 2);

        System.out.printf("A área do quadrado cujo lado é %s cm é de %s cm.\n", lado, areaQuadrado);

        System.out.println();
        System.out.println(" ** ** ** ");
        System.out.println();


        /**
         * Escreva um código que receba o tamanho do lado de um retangulo, calcule sua área
         * e exiba na tela. --- fórmula: área = base X altura (ou largura X comprimento).
         */

        System.out.println("Vamos calcular a área de um RETÂNGULO! ");
        System.out.println("Insira as medidas dos lados do retângulo em centímetros (use . ao invés de ,):");
        
        System.out.println("Insira o valor da base:");
        double base = entrada.nextDouble();
        System.out.println("Insira o valor da altura:");
        double altura = entrada.nextDouble();
        entrada.nextLine(); // <-- LIMPA o "enter" que sobrou no buffer do scanner.

        double areaRetangulo = base * altura;

        System.out.printf("A área do retângulo cuja base é %s cm e al altura é %s cm é de %s cm.\n", base, altura, areaRetangulo);

        System.out.println();
        System.out.println(" ** ** ** ");
        System.out.println();

        /**
         * Escreva um código que receba o nome e a idade de 2 pessoas e imprima na diferença
         * de idade entre elas na tela.
         */

        System.out.println("Vamos calcular a diferença de idade entre duas pessoas!");
        
        System.out.println("Digite o nome da PRIMEIRA pessoa:");
        String primeiraPessoa = entrada.nextLine();
        System.out.println("Digite a idade da PRIMEIRA pessoa:");
        int idadePrimeiraPessoa = entrada.nextInt();
        entrada.nextLine(); // <-- LIMPA o "enter" que sobrou no buffer do scanner.
        
        System.out.println("Digite o nome da SEGUNDA pessoa:");
        String segundaPessoa = entrada.nextLine();
        System.out.println("Digite a idade da SEGUNDA pessoa:");
        int idadeSegundaPessoa = entrada.nextInt();
        entrada.nextLine(); // <-- LIMPA o "enter" que sobrou no buffer do scanner.

        var difIdade = idadePrimeiraPessoa - idadeSegundaPessoa;

        System.out.printf("A diferença de idade entre %s e %s é de %s anos\n", primeiraPessoa, segundaPessoa, difIdade);




        // Fechando a entrada do Scanner
        entrada.close();


    }
}
