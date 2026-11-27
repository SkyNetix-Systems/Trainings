package com.skynetixsystems.course.core; /**
 * GENERICS - Java 17
 * Covers: generic classes, generic methods, bounded type parameters,
 * wildcards, and type safety.
 * Run: javac Generics.java && java Generics
 */
import java.util.*;

public class Generics {
    public static void main(String[] args) {
        // The type argument makes this box store only String values
        Box<String> messageBox = new Box<>();
        messageBox.set("Hello Generics");
        System.out.println(messageBox.get());

        Box<Integer> numberBox = new Box<>();
        numberBox.set(123);
        System.out.println(numberBox.get());

        // Generic method infers T from the argument
        printItem("Java");
        printItem(500);

        // Bounded type parameter: T must be a Number or its subclass
        System.out.println("Double: " + doubleValue(12));
        System.out.println("Double: " + doubleValue(2.5));

        List<Integer> integers = List.of(10, 20, 30);
        printNumbers(integers); // List<Integer> is accepted by ? extends Number

        List<Number> destination = new ArrayList<>();
        addSampleNumbers(destination); // ? super Integer accepts Number
        System.out.println("Destination: " + destination);
    }

    static <T> void printItem(T item) {
        System.out.println("Item: " + item);
    }

    static <T extends Number> double doubleValue(T value) {
        return value.doubleValue() * 2;
    }

    // Producer: read Number values from a list
    static void printNumbers(List<? extends Number> values) {
        for (Number value : values) System.out.println("Number: " + value);
    }

    // Consumer: can add Integer values to this list
    static void addSampleNumbers(List<? super Integer> values) {
        values.add(10);
        values.add(20);
    }
}

class Box<T> {
    private T value;
    void set(T value) { this.value = value; }
    T get() { return value; }
}
