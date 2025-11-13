package com.adrian.animals;

public class Eagle extends Bird {
    @Override
    public void fly() {
        super.fly();
        System.out.println("The eagle soars high in the sky!");
    }
}