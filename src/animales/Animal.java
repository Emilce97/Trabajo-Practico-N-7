/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author Emilce
 */
public class Animal {

    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public void describirAnimal() {
        System.out.println("Este es un animal llamado: " + nombre);
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido genérico.");
    }
}