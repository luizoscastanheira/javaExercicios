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

// A classe Pet representa nosso Pet que vai tomar banho ou não
public class Pet {
    // 1 - Atributos
    private final String name;  // O nome do Pet
    private boolean clean;      // Infomra se o Pet está limpo ou não (true OR false)
    
    // 2 - Construtor - Já recebe um nome ao ser criado e vai inicializar como clean = false
    public Pet(String name){
        this.name = name;
        this.clean = false;
    }
    
    // 3 - Métodos
    // Método simples que retorna "clean" se dissermos que o pet está limpo
    public boolean isClean(){
        return clean;
    }
    
    // 4 - getters e setters
    // retornado o nome do Pet
    public String getName(){
        return name;
    }
    // Alterando o atributo clean do Pet para "settar" ele como limpo ou não
    public void setClean(boolean clean){
        this.clean = clean;
    }
    
}
