package com.skynetixsystems.course.core;

/**
 * INHERITANCE - Java 17
 * Covers: extends, super, overriding, protected members, multilevel and
 * hierarchical inheritance, and polymorphism through a parent reference.
 * Run: javac Inheritance.java && java Inheritance
 */
public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog("Bruno");
        dog.eat();       // inherited method
        dog.makeSound(); // overridden method
        dog.fetch();     // Dog-specific method

        Animal animal = new Dog("Max"); // runtime polymorphism
        animal.makeSound();             // Dog implementation runs

        Vehicle vehicle = new ElectricCar("Tata", "Nexon EV");
        vehicle.start();
        ((ElectricCar) vehicle).charge();

        System.out.println("Dog name: " + dog.name);
    }
}

class Animal {
    protected String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }

    void makeSound() {
        System.out.println(name + " makes a sound.");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name); // calls the parent constructor
    }

    @Override
    void makeSound() {
        System.out.println(name + " barks.");
    }

    void fetch() {
        System.out.println(name + " is fetching the ball.");
    }
}

class Vehicle {
    protected String brand;
    protected String model;

    Vehicle(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    void start() {
        System.out.println(brand + " " + model + " started.");
    }
}

class ElectricCar extends Vehicle {
    ElectricCar(String brand, String model) {
        super(brand, model);
    }

    void charge() {
        System.out.println(model + " battery is charging.");
    }
}
