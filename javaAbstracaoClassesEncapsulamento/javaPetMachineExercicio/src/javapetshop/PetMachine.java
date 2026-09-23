/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javapetshop;

/**
 *
 * @author thelosc
 *
 */
// A classe PetMachine representa nossa máquina de lavar os Pets
public class PetMachine {

    // 1 - Atributos - baseado nas especificações - pode variar de acordo com a visão do analista
    private boolean clean = true;      // se a máquina está limpa ou não
    private int water = 30;          // quantidade de litros de agua que a máquina tem
    private int shampoo = 10;        // quantidade de shampoo que a máquina tem
    private Pet pet;            // se tem um Pet na máquina (se está em uso)

    // 2 Construtor - nao vamos mudar o construtor padrão nesta primeira versao
    public PetMachine() {

    }

    // 3 - Métodos - baseado nas especificações - pode variar de acordo com a visão do analista
    // Dar banho no Pet
    public void takeAShower() {
        if (this.pet == null) {
            System.out.println("Coloque o Pet na máquina para iniciar o banho!");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;

        pet.setClean(true);
        System.out.println("O Pet " + pet.getName() + " está limpo.");
    }

    // Colocar agua na máquina
    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade de água da máquina está no máximo");
            return;
        }
        water += 2;
    }

    // Colocar shampoo na máquina
    public void addShampoo() {
        if (water == 10) {
            System.out.println("A capacidade de shampoo da máquina está no máximo");
            return;
        }
        shampoo += 2;
    }

    // Verificar SE tem Pet no banho
    public boolean hasPet() {
        return pet != null; // vai retornar true SE o ATRIBUTO pet for diferente de null caso contrário retorna false
    }

    // Remover o Pet da máquina
    public void removePet() {
        this.clean = this.pet.isClean();
        System.out.println("O pet " + this.pet.getName() + " foi tirado da máquina.");
        this.pet = null;

    }

    // Limpar a máquina
    public void wash() {
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A máquina foi limpa.");
    }

    // 4 - Getters e Setters
    // vamos apenas criar getters para saber os níveis de agua e de shampoo
    // saber o nível de agua na máquina
    public int getWater() {
        return water;
    }

    // saber o nivel de shampoo na máquina
    public int getShampoo() {
        return shampoo;
    }

    // colocar o pet na máquina
    public void setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("A máquina esta suja, para se colocar um Pet é necessário limpá-la.");
            return;
        }

        if (hasPet()) {
            System.out.println("O pet " + this.pet + " está na máquina neste momento.");
            return;
        }

        this.pet = pet;
    }

}
