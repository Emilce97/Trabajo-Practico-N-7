/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author Emilce
 */
import java.util.ArrayList;

public class MainAnimales {
    public static void main(String[] args) {

        ArrayList<Animal> animales = new ArrayList<>();

        animales.add(new Perro("Firulais"));
        animales.add(new Gato("Michi"));
        animales.add(new Vaca("Lola"));
        animales.add(new Perro("Rocky"));
        animales.add(new Gato("Nieve"));

        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido();  // POLIMORFISMO
            System.out.println("-----------------");
        }
    }
}