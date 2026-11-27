package com.skynetixsystems.course.core;

/**
 * ABSTRACTION - Java 17
 * Covers: abstract classes, abstract and concrete methods, interfaces,
 * implementation, interface references, and default methods.
 * Run: javac Abstraction.java && java Abstraction
 */
public class Abstraction {
    public static void main(String[] args) {
        Shape circle = new Circle(4);
        Shape rectangle = new Rectangle(5, 3);
        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
        circle.describe();

        Payment payment = new UpiPayment();
        payment.pay(750);
        payment.printReceipt();
    }
}

// Abstract class cannot be instantiated directly
abstract class Shape {
    abstract double area(); // subclasses must implement this

    void describe() {       // concrete method
        System.out.println("Every shape has an area.");
    }
}

class Circle extends Shape {
    private final double radius;
    Circle(double radius) { this.radius = radius; }

    @Override
    double area() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    private final double length, width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() { return length * width; }
}

// An interface defines a contract that implementing classes agree to fulfil
interface Payment {
    void pay(double amount);

    default void printReceipt() {
        System.out.println("Payment receipt generated.");
    }
}

class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI.");
    }
}
