package com.skynetixsystems.course.core;

/**
 * METHODS IN JAVA - Java 17
 * Covers: declaration, parameters, return values, overloading, varargs,
 * pass-by-value, recursion, static/instance methods, and array parameters.
 * Run: javac Methods.java && java Methods
 */
public class Methods {
    public static void main(String[] args) {
        System.out.println("1. Calling a method");
        greet();

        System.out.println("\n2. Parameters and return values");
        System.out.println("Area: " + rectangleArea(5, 3));

        System.out.println("\n3. Method overloading");
        System.out.println("add(int,int): " + add(10, 20));
        System.out.println("add(double,double): " + add(2.5, 3.7));
        System.out.println("add(int,int,int): " + add(1, 2, 3));

        System.out.println("\n4. Varargs");
        System.out.println("Total: " + total(1, 2, 3, 4));

        System.out.println("\n5. Pass-by-value");
        int number = 10;
        changePrimitive(number);
        System.out.println("Primitive remains: " + number);
        int[] data = {1, 2};
        changeArray(data);
        System.out.println("Array after method: " + java.util.Arrays.toString(data));

        System.out.println("\n6. Recursion");
        System.out.println("5! = " + factorial(5));

        System.out.println("\n7. Static and instance methods");
        System.out.println("Static: " + Calculator.multiply(4, 5));
        System.out.println("Instance: " + new Calculator().subtract(9, 4));

        System.out.println("\n8. Returning an array");
        System.out.println(java.util.Arrays.toString(createSequence(5)));
    }

    // A method with no parameters and no return value
    static void greet() {
        System.out.println("Hello from a Java method!");
    }

    // Parameters receive input; return sends a result to the caller
    static int rectangleArea(int length, int width) {
        return length * width;
    }

    // Same method name, different parameter lists = overloading
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int add(int a, int b, int c) { return a + b + c; }

    // Varargs accepts zero or more int arguments
    static int total(int... values) {
        int result = 0;
        for (int value : values) result += value;
        return result;
    }

    // Java passes a copy of the primitive value
    static void changePrimitive(int value) {
        value = 999;
    }

    // Java passes a copy of the reference; the referenced array can be mutated
    static void changeArray(int[] values) {
        values[0] = 99;
    }

    // Recursive method: base case prevents infinite recursion
    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static int[] createSequence(int size) {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) result[i] = i + 1;
        return result;
    }

    static class Calculator {
        static int multiply(int a, int b) { return a * b; }
        int subtract(int a, int b) { return a - b; }
    }
}
