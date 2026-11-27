package com.skynetixsystems.course.core; /**
 * EXCEPTION HANDLING - Java 17
 * Covers: try, catch, finally, multiple catches, multi-catch, throw,
 * throws, custom exceptions, and try-with-resources.
 * Run: javac ExceptionHandling.java && java ExceptionHandling
 */
import java.io.BufferedReader;
import java.io.StringReader;
import java.io.IOException;

public class ExceptionHandling {
    public static void main(String[] args) {
        System.out.println("1. try-catch");
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException ex) {
            System.out.println("Cannot divide by zero: " + ex.getMessage());
        } finally {
            System.out.println("Finally executes whether an exception occurs or not.");
        }

        System.out.println("\n2. Multiple catch blocks");
        try {
            int[] values = {10, 20};
            System.out.println(values[5]);
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Invalid array index.");
        } catch (RuntimeException ex) {
            System.out.println("Some runtime problem occurred.");
        }

        System.out.println("\n3. Multi-catch");
        try {
            int number = Integer.parseInt("abc");
            System.out.println(number);
        } catch (NumberFormatException | NullPointerException ex) {
            System.out.println("Input could not be processed.");
        }

        System.out.println("\n4. throw and throws");
        try {
            validateAge(15);
        } catch (InvalidAgeException ex) {
            System.out.println("Validation failed: " + ex.getMessage());
        }

        System.out.println("\n5. try-with-resources");
        try (BufferedReader reader = new BufferedReader(new StringReader("Java\nSpring Boot"))) {
            System.out.println(reader.readLine());
            System.out.println(reader.readLine());
        } catch (IOException ex) {
            System.out.println("Read failed: " + ex.getMessage());
        }
    }

    // throws declares a checked exception; throw actually raises it
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18.");
        }
        System.out.println("Age accepted.");
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}
