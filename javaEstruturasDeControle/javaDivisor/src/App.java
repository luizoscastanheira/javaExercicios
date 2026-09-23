
// importações
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, Números");

        // Variáveis
        double numeroInicial = 0;
        double proximoNumero = 0;
        double maiorQueNumeroInicial = 0;
        boolean opcao = true;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Insira um número inicial: ");
        numeroInicial = entrada.nextDouble();

        System.out.println("Seu número inicial digitado é: " + numeroInicial);

        while (opcao) {
            System.out.println("Insira o próximo número maior que o inicial: ");
            proximoNumero = entrada.nextDouble();
            System.out.println("O numero digitado foi: " + proximoNumero);

            if (proximoNumero > numeroInicial) {
                maiorQueNumeroInicial = proximoNumero;

                if (maiorQueNumeroInicial % numeroInicial != 0) {
                    System.out.printf("O número %s dividido por %s deu resto diferente de 0, é impar. \n", maiorQueNumeroInicial, numeroInicial);

                    opcao = false;
                }
            } else {
                maiorQueNumeroInicial = 0;
                System.out.printf("O número %s dividido por %s deu resto igual a zero, é par. \n", maiorQueNumeroInicial, numeroInicial);
            }

            

        }

        System.out.println("O brigado por testar o programa");

        entrada.close();

    }
}
