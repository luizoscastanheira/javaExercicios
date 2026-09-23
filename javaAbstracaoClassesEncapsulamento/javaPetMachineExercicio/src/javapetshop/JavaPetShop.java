/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javapetshop;

// Importações
import java.util.Scanner;

/**
 *
 * @author operador
 *
 */
public class JavaPetShop {

    /**
     * @param args the command line arguments
     */
    // Não vamos colocar o scanner dentre de main para facilitar seu acesso e uso
    // Implementando o scanner de tecla
    private final static Scanner scanner = new Scanner(System.in);

    // Implementando a PetMachine
    private final static PetMachine petMachine = new PetMachine();

    public static void main(String[] args) {

        var option = -1;    // veriável que vai receber as opções de menu

        // Implementando um menu
        do {
            System.out.println("=== Escolha uma das opções abaixo: ===");
            System.out.println();
            System.out.println("1 - Dar banho no Pet.");
            System.out.println("2 - Abastecer a máquina com água.");
            System.out.println("3 - Abastecer a máquina com shampoo.");
            System.out.println("4 - Verificar água da máquina.");
            System.out.println("5 - Verificar shampoo da máquina");
            System.out.println("6 - Verificar se tem Pet no banho.");
            System.out.println("7 - Colocar o pet na máquina");
            System.out.println("8 - Retirar Pet da Máquina");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - SAIR do sistema");

            option = scanner.nextInt(); // recebe do usuário a opção 

            // um switch vai elaborar por baixo dos panos o esquema de escolha de opções
            // do menu listado logo acima
            switch (option) {
                case 1:
                    // Dar banho no Pet
                    takeAShowerInPet();
                    break;
                case 2:
                    // Abastecer a máquina com água
                    setWater();
                    break;
                case 3:
                    // Abastecer a máquina shampoo
                    setShampoo();
                    break;
                case 4:
                    // Verificar água na máquina
                    checkWaterInMachine();
                    break;
                case 5:
                    // Verificar shampoo na máquina
                    checkShampooInMachine();
                    break;
                case 6:
                    // Verificar SE tem Pet no banho
                    checkIfHasPetInMachine();
                    break;
                case 7:
                    // Colocando o Pet na máquina
                    setPetInPetMachine();
                    break;
                case 8:
                    // Retirando o Pet da Máquina
                    petMachine.removePet();
                    break;
                case 9:
                    // Limpar a máquina
                    petMachine.wash();
                    break;
                case 0:
                    // Sair do sistema
                    System.exit(0);
                    break;
                default:
                    System.out.println("Você digitou uma opção inválida.");
                    break;
            }

        } while (option != 0);

    }
    // Aqui vamos trabalhar alguns métodos fora do while a serem chamados de dentro do mesmo
    // isso vai evitar sobrecarregar a estrutura do menu
    // vamos usar alguns nomes iguais aos das classes para facilitar a empreensão do código

    // NOTE que os métodos são escritos FORA do metodo main
    // 1 - Dar Banho no Pet
    private static void takeAShowerInPet() {
        System.out.println("Dando banho no pet.");
        petMachine.takeAShower();
    }

    // 2 - Abastecer a máquina com agua
    private static void setWater() {
        System.out.println("Tentando colocar água na máquina...");
        petMachine.addWater();
    }

    // 3 - Abastecer a máquina shampoo
    private static void setShampoo() {
        System.out.println("Tentando colocar shampoo na máquina...");
        petMachine.addShampoo();
    }

    // 4 - Verificar agua na máquina
    public static void checkWaterInMachine() {
        var nivelDaAgua = petMachine.getWater();
        System.out.println("O nível atual de agua na máquina é de " + nivelDaAgua + " litro(s).");
    }

    // 5 - Verificar shampoo na máquina
    public static void checkShampooInMachine() {
        var nivelDoShampoo = petMachine.getShampoo();
        System.out.println("O nível atual de Shampoo na máquina é de " + nivelDoShampoo + " litro(s).");
    }

    // 6 - Verificar SE tem Pet no banho
    public static void checkIfHasPetInMachine() {
        var hasPet = petMachine.hasPet();
        System.out.println(hasPet ? "Tem Pet na máquina" : "Não tem pet na máquina");
    }

    // 7 - Colocar o Pet na máquina
    public static void setPetInPetMachine() {

        var name = "";
        // uma pequena validação para evitar nome vazio
        while (name == null || name.isEmpty()) {
            System.out.println("Informe o nome do pet");
            name = scanner.nextLine();

        }

        var pet = new Pet(name);
        petMachine.setPet(pet);
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina.");

        /* teste de validação de minha autoria
        if (!petMachine.hasPet()) {
            var pet = new Pet(name);
            petMachine.setPet(pet);
            System.out.println("O pet " + pet.getName() + " foi colocado na máquina.");

        } else {
            System.out.println("Já temos um pet na máquina, aguarde.");
        }
         */
    }

    // 8 - Retirar o pet da Máquina - ou uso uma método que o chame OU
    // posso chamar petMachine.removePet() direto no case
    //public static void getPetFromMachine() {
    //    petMachine.removePet();
    //}
    // 9 -
}
