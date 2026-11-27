package com.skynetixsystems.course.core;

/**
 * CLASSES AND OBJECTS - Java 17
 * Covers: class, object, fields, methods, constructors, this, constructor
 * overloading, object references, static members, and toString().
 * Run: javac ClassesObjects.java && java ClassesObjects
 */
public class ClassesObjects {
    public static void main(String[] args) {
        // Creating objects with the new keyword
        Car car1 = new Car("Honda", "City", 2022);
        Car car2 = new Car("Tata", "Tiago", 2024);

        car1.start();
        car2.start();
        System.out.println(car1);
        System.out.println("Number of cars created: " + Car.count);

        // Two variables can refer to the same object
        Car anotherReference = car1;
        anotherReference.setYear(2023);
        System.out.println("Updated through second reference: " + car1.getYear());

        // Constructor overloading
        Book book1 = new Book("Java Basics");
        Book book2 = new Book("Spring Boot", 450);
        System.out.println(book1);
        System.out.println(book2);
    }
}

class Car {
    private String brand;
    private String model;
    private int year;
    static int count;

    // Constructor initializes object state; it has no return type
    Car(String brand, String model, int year) {
        this.brand = brand; // this refers to the current object
        this.model = model;
        this.year = year;
        count++;
    }

    void start() {
        System.out.println(brand + " " + model + " engine started.");
    }

    int getYear() { return year; }
    void setYear(int year) { this.year = year; }

    @Override
    public String toString() {
        return "Car{brand='" + brand + "', model='" + model + "', year=" + year + "}";
    }
}

class Book {
    private String title;
    private int pages;

    Book(String title) { this(title, 0); } // constructor chaining with this()
    Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', pages=" + pages + "}";
    }
}
