package com.adrian;

import com.adrian.vehicles.*;
import com.adrian.people.*;
import com.adrian.animals.*;
import com.adrian.company.*;
import com.adrian.shapes.*;
import com.adrian.tech.*;
import com.adrian.bank.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.move();
        car.honk();

        Student s = new Student("Alice", 20, 9.5);
        s.study();

        Animal dog = new Dog();
        Animal cat = new Cat();
        dog.makeSound();
        cat.makeSound();

        Manager m = new Manager("John", 5000, "IT");
        System.out.println(m.name + " manages " + m.department);

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());

        Eagle eagle = new Eagle();
        eagle.fly();

        Phone phone = new Phone();
        phone.call("123-456");

        SavingsAccount sa = new SavingsAccount(1000, 5);
        sa.deposit(500);
        sa.addInterest();
        sa.withdraw(200);

        Vehicle2 v1 = new Car2();
        Vehicle2 v2 = new Bike();
        Vehicle2 v3 = new Truck();
        v1.describe();
        v2.describe();
        v3.describe();

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Cat());
        animals.add(new Bird());
        for (Animal a : animals) {
            a.makeSound();
        }
    }
}
