package com.adrian.animals;

public class Bird extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Chirp chirp");
    }

    public void fly() {
        System.out.println("The bird is flying.");
    }
}