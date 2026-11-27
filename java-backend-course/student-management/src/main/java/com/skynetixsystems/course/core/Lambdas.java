package com.skynetixsystems.course.core; /**
 * LAMBDA EXPRESSIONS - Java 17
 * Covers: functional interfaces, lambda syntax, parameters, block lambdas,
 * built-in functional interfaces, method references, and Comparator.
 * Run: javac Lambdas.java && java Lambdas
 */
import java.util.*;
import java.util.function.*;

public class Lambdas {
    public static void main(String[] args) {
        // Lambda implements the single abstract method of a functional interface
        Greeting greeting = name -> System.out.println("Hello, " + name);
        greeting.sayHello("SkyNetix students");

        // Multiple parameters
        Calculator add = (a, b) -> a + b;
        System.out.println("Addition: " + add.calculate(10, 20));

        // Block lambda with multiple statements and explicit return
        Calculator maximum = (a, b) -> {
            System.out.println("Comparing " + a + " and " + b);
            return Math.max(a, b);
        };
        System.out.println("Maximum: " + maximum.calculate(7, 9));

        // Predicate: takes input and returns boolean
        Predicate<Integer> isEven = number -> number % 2 == 0;
        System.out.println("Is 8 even? " + isEven.test(8));

        // Function: transforms one value into another
        Function<String, Integer> length = text -> text.length();
        System.out.println("Length: " + length.apply("Java"));

        // Consumer: accepts input and returns no result
        Consumer<String> printer = text -> System.out.println("Message: " + text);
        printer.accept("Lambda consumer");

        // Supplier: produces a value
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println("Generated value: " + randomValue.get());

        // Method reference: shorter form of a compatible lambda
        List<String> names = new ArrayList<>(List.of("Ravi", "Asha", "Neha"));
        names.forEach(System.out::println);

        // Comparator lambda
        names.sort((first, second) -> first.compareToIgnoreCase(second));
        System.out.println("Sorted: " + names);
    }
}

@FunctionalInterface
interface Greeting {
    void sayHello(String name);
}

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}
