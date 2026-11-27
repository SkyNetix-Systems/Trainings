package com.skynetixsystems.course.core;/*
 * Operators.java
 * SkyNetix Systems - Java Backend Development Training
 *
 * Java 17 operator reference with runnable examples.
 *
 * How to run:
 *   javac Operators.java
 *   java Operators
 *
 * Notes:
 * - Run this file as a standalone Java program.
 * - Integer division drops the fractional part.
 * - && and || use short-circuit evaluation.
 * - &, | and ^ can work with integer bits or boolean values.
 */

public class Operators {

    public static void main(String[] args) {
        arithmeticOperators();
        unaryOperators();
        relationalOperators();
        equalityOperators();
        logicalOperators();
        bitwiseOperators();
        shiftOperators();
        assignmentOperators();
        conditionalOperator();
        instanceofOperator();
        stringConcatenation();
        operatorPrecedence();
        commonMistakes();
    }

    // ------------------------------------------------------------
    // 1. ARITHMETIC OPERATORS: + - * / %
    // ------------------------------------------------------------
    static void arithmeticOperators() {
        section("1. ARITHMETIC OPERATORS");

        int a = 20;
        int b = 6;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b)); // Addition: 26
        System.out.println("a - b = " + (a - b)); // Subtraction: 14
        System.out.println("a * b = " + (a * b)); // Multiplication: 120
        System.out.println("a / b = " + (a / b)); // Integer division: 3
        System.out.println("a % b = " + (a % b)); // Remainder: 2

        double x = 20.0;
        double y = 6.0;
        System.out.println("20.0 / 6.0 = " + (x / y)); // Decimal division

        // + can also join strings. See stringConcatenation().
    }

    // ------------------------------------------------------------
    // 2. UNARY OPERATORS: + - ++ -- ! ~
    // ------------------------------------------------------------
    static void unaryOperators() {
        section("2. UNARY OPERATORS");

        int number = 10;

        System.out.println("+number = " + (+number)); // Unary plus: 10
        System.out.println("-number = " + (-number)); // Unary minus: -10

        int positive = 5;
        System.out.println("Initial positive = " + positive);

        System.out.println("++positive = " + (++positive)); // Pre-increment: 6
        System.out.println("positive++ = " + (positive++)); // Post-increment prints 6
        System.out.println("After post-increment = " + positive); // 7

        System.out.println("--positive = " + (--positive)); // Pre-decrement: 6
        System.out.println("positive-- = " + (positive--)); // Post-decrement prints 6
        System.out.println("After post-decrement = " + positive); // 5

        boolean isJavaFun = true;
        System.out.println("!isJavaFun = " + (!isJavaFun)); // Logical NOT: false

        int bits = 5; // Binary: 00000101 (for an 8-bit illustration)
        System.out.println("~5 = " + (~bits)); // Bitwise complement: -6
    }

    // ------------------------------------------------------------
    // 3. RELATIONAL OPERATORS: < > <= >=
    // They always produce a boolean result.
    // ------------------------------------------------------------
    static void relationalOperators() {
        section("3. RELATIONAL OPERATORS");

        int age = 21;
        int votingAge = 18;

        System.out.println("age < 18  = " + (age < votingAge));
        System.out.println("age > 18  = " + (age > votingAge));
        System.out.println("age <= 21 = " + (age <= 21));
        System.out.println("age >= 18 = " + (age >= votingAge));
    }

    // ------------------------------------------------------------
    // 4. EQUALITY OPERATORS: == !=
    // For primitives, compare values. For objects, == compares
    // references; use equals() to compare many object values.
    // ------------------------------------------------------------
    static void equalityOperators() {
        section("4. EQUALITY OPERATORS");

        int first = 100;
        int second = 100;

        System.out.println("first == second = " + (first == second));
        System.out.println("first != second = " + (first != second));

        String name1 = new String("Java");
        String name2 = new String("Java");

        System.out.println("name1 == name2 = " + (name1 == name2));
        System.out.println("name1.equals(name2) = " + name1.equals(name2));
    }

    // ------------------------------------------------------------
    // 5. LOGICAL OPERATORS: && || !
    // Used with boolean expressions.
    // ------------------------------------------------------------
    static void logicalOperators() {
        section("5. LOGICAL OPERATORS");

        int age = 25;
        boolean hasIdCard = true;

        // AND: both conditions must be true.
        System.out.println("Adult AND has ID = "
                + (age >= 18 && hasIdCard));

        // OR: at least one condition must be true.
        System.out.println("Adult OR has ID = "
                + (age >= 18 || hasIdCard));

        // NOT: reverses true/false.
        System.out.println("NOT has ID = " + (!hasIdCard));

        // Short-circuit AND: right side is not evaluated if left is false.
        int value = 0;
        boolean safeAnd = (value != 0) && (100 / value > 1);
        System.out.println("Short-circuit AND avoids division by zero: " + safeAnd);

        // Short-circuit OR: right side is not evaluated if left is true.
        boolean safeOr = (value == 0) || (100 / value > 1);
        System.out.println("Short-circuit OR avoids division by zero: " + safeOr);
    }

    // ------------------------------------------------------------
    // 6. BITWISE OPERATORS: & | ^ ~
    // These operate on individual bits for integral types.
    // & | ^ also work with boolean operands (without short-circuiting).
    // ------------------------------------------------------------
    static void bitwiseOperators() {
        section("6. BITWISE OPERATORS");

        int a = 5; // Binary: 0101
        int b = 3; // Binary: 0011

        System.out.println("a = " + a + " (" + binary4(a) + ")");
        System.out.println("b = " + b + " (" + binary4(b) + ")");

        System.out.println("a & b = " + (a & b)); // AND: 0001 = 1
        System.out.println("a | b = " + (a | b)); // OR:  0111 = 7
        System.out.println("a ^ b = " + (a ^ b)); // XOR: 0110 = 6
        System.out.println("~a = " + (~a));       // Complement of all 32 bits: -6

        boolean p = true;
        boolean q = false;
        System.out.println("true & false = " + (p & q));
        System.out.println("true | false = " + (p | q));
        System.out.println("true ^ false = " + (p ^ q));
    }

    // ------------------------------------------------------------
    // 7. SHIFT OPERATORS: << >> >>>
    // ------------------------------------------------------------
    static void shiftOperators() {
        section("7. SHIFT OPERATORS");

        int number = 8; // Binary: ...00001000

        System.out.println("8 << 1 = " + (number << 1)); // Left shift: 16
        System.out.println("8 << 2 = " + (number << 2)); // Left shift: 32
        System.out.println("8 >> 1 = " + (number >> 1)); // Signed right shift: 4

        int negative = -8;
        System.out.println("-8 >> 1 = " + (negative >> 1));   // Sign bit is retained
        System.out.println("-8 >>> 1 = " + (negative >>> 1)); // Zero-filled right shift

        // For positive integers, >> and >>> often give the same result.
    }

    // ------------------------------------------------------------
    // 8. ASSIGNMENT OPERATORS
    // =, +=, -=, *=, /=, %=, &=, |=, ^=, <<=, >>=, >>>=
    // ------------------------------------------------------------
    static void assignmentOperators() {
        section("8. ASSIGNMENT OPERATORS");

        int number = 10; // Simple assignment (=)
        System.out.println("number = " + number);

        number += 5;  // number = number + 5
        System.out.println("number += 5 -> " + number);

        number -= 3;  // number = number - 3
        System.out.println("number -= 3 -> " + number);

        number *= 2;  // number = number * 2
        System.out.println("number *= 2 -> " + number);

        number /= 4;  // number = number / 4
        System.out.println("number /= 4 -> " + number);

        number %= 3;  // number = number % 3
        System.out.println("number %= 3 -> " + number);

        int flags = 6; // Binary 0110
        flags &= 3;    // Bitwise AND assignment
        System.out.println("6 &= 3 -> " + flags);

        flags = 6;
        flags |= 3;    // Bitwise OR assignment
        System.out.println("6 |= 3 -> " + flags);

        flags = 6;
        flags ^= 3;    // Bitwise XOR assignment
        System.out.println("6 ^= 3 -> " + flags);

        int shift = 4;
        shift <<= 1;
        System.out.println("4 <<= 1 -> " + shift);

        shift = 8;
        shift >>= 1;
        System.out.println("8 >>= 1 -> " + shift);

        shift = -8;
        shift >>>= 1;
        System.out.println("-8 >>>= 1 -> " + shift);
    }

    // ------------------------------------------------------------
    // 9. CONDITIONAL / TERNARY OPERATOR: ? :
    // Syntax: condition ? valueIfTrue : valueIfFalse
    // ------------------------------------------------------------
    static void conditionalOperator() {
        section("9. CONDITIONAL (TERNARY) OPERATOR");

        int marks = 72;

        String result = (marks >= 40) ? "PASS" : "FAIL";
        System.out.println("Result = " + result);

        int a = 15;
        int b = 25;
        int maximum = (a > b) ? a : b;
        System.out.println("Maximum = " + maximum);

        // Ternary expressions can be nested, but avoid deeply nested
        // expressions because they are difficult to read.
    }

    // ------------------------------------------------------------
    // 10. instanceof OPERATOR
    // Checks whether an object is an instance of a given type.
    // ------------------------------------------------------------
    static void instanceofOperator() {
        section("10. instanceof OPERATOR");

        Object value = "Hello Java";

        System.out.println("value instanceof String = "
                + (value instanceof String));
        System.out.println("value instanceof Integer = "
                + (value instanceof Integer));

        // Java 16+ pattern matching for instanceof:
        if (value instanceof String text) {
            System.out.println("String length = " + text.length());
        }
    }

    // ------------------------------------------------------------
    // 11. STRING CONCATENATION USING +
    // ------------------------------------------------------------
    static void stringConcatenation() {
        section("11. STRING CONCATENATION (+)");

        String firstName = "Asha";
        String lastName = "Sharma";
        String fullName = firstName + " " + lastName;

        System.out.println("Full name = " + fullName);
        System.out.println("Welcome " + firstName + "!");

        // Parentheses matter because + is also numeric addition.
        System.out.println("2 + 3 = " + (2 + 3));
        System.out.println("2 + 3 = " + 2 + 3);
    }

    // ------------------------------------------------------------
    // 12. OPERATOR PRECEDENCE
    // Parentheses make expressions easier to understand.
    // ------------------------------------------------------------
    static void operatorPrecedence() {
        section("12. OPERATOR PRECEDENCE");

        int answer1 = 10 + 2 * 3;
        int answer2 = (10 + 2) * 3;

        System.out.println("10 + 2 * 3 = " + answer1);     // 16
        System.out.println("(10 + 2) * 3 = " + answer2);   // 36

        boolean answer3 = 10 > 5 && 8 > 3;
        System.out.println("10 > 5 && 8 > 3 = " + answer3);

        System.out.println("Tip: use parentheses when an expression may be unclear.");
    }

    // ------------------------------------------------------------
    // 13. COMMON MISTAKES
    // ------------------------------------------------------------
    static void commonMistakes() {
        section("13. COMMON MISTAKES");

        int a = 5;
        int b = 2;

        System.out.println("Integer division 5 / 2 = " + (a / b)); // 2
        System.out.println("Decimal division 5.0 / 2 = " + (5.0 / b)); // 2.5

        // Use == for primitive value comparison.
        // For String content comparison, normally use equals().
        String one = "Java";
        String two = new String("Java");
        System.out.println("one.equals(two) = " + one.equals(two));

        // Avoid comparing floating-point calculations with == when
        // a tolerance-based comparison is more appropriate.
        double result = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 = " + result);
        System.out.println("Use tolerance for floating-point comparison: "
                + (Math.abs(result - 0.3) < 0.000001));

        // Do not divide by zero. Integer division by zero throws
        // ArithmeticException.
        System.out.println("Division by zero is intentionally not executed.");
    }

    // Helper method to print a section heading.
    static void section(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }

    // Shows the lowest four bits for teaching examples.
    static String binary4(int value) {
        return String.format("%4s", Integer.toBinaryString(value & 0b1111))
                .replace(' ', '0');
    }
}
