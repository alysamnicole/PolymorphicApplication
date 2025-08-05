/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polymorphicapplication;


/**
 *
 * @author alysamiller
 */


public class Dog extends Animal {

    // Constructor for Dog
    public Dog() {
        // Call the superclass constructor
        super();
    }

    // Override the speak() method
    @Override
    public void speak() {
        System.out.println("Woof! Woof!");
    }
}