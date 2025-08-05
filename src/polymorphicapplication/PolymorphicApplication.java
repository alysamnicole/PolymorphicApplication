/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package polymorphicapplication;


/**
 *
 * @author alysamiller
 */


public class PolymorphicApplication {

    public static void main(String[] args) {
        // Create an array of Animal references
        Animal[] animals = new Animal[3];

        // Create instances of Dog, Cat, and Horse
        animals[0] = new Dog();   // Dog object
        animals[1] = new Cat();   // Cat object
        animals[2] = new Horse(); // Horse object

        // Loop through the array and call speak() for each animal
        for (Animal animal : animals) {
            animal.speak();  // Call the overridden method based on the actual object type
        }
    }
}

