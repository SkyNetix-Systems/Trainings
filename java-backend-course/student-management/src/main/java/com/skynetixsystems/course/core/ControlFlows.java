package com.skynetixsystems.course.core;/*
 * ControlFlows.java
 * SkyNetix Systems - Java Backend Development Training
 *
 * Java 17 reference file covering common control-flow statements:
 * 1. if
 * 2. if-else
 * 3. if-else-if ladder
 * 4. nested if
 * 5. switch statement (traditional and arrow-style)
 * 6. while loop
 * 7. do-while loop
 * 8. for loop
 * 9. enhanced for loop
 * 10. nested loops
 * 11. break
 * 12. continue
 * 13. return
 * 14. labeled break and continue
 * 15. exception flow with try-catch-finally (brief demonstration)
 *
 * Run:
 *   javac ControlFlows.java
 *   java ControlFlows
 */

public class ControlFlows {

    public static void main(String[] args) {
        ifStatement();
        ifElseStatement();
        ifElseIfLadder();
        nestedIfStatement();
        traditionalSwitch();
        switchExpressionAndArrowLabels();
        whileLoop();
        doWhileLoop();
        forLoop();
        enhancedForLoop();
        nestedLoops();
        breakStatement();
        continueStatement();
        returnStatementDemo();
        labeledBreak();
        labeledContinue();
        exceptionControlFlow();
    }

    // ------------------------------------------------------------
    // 1. IF STATEMENT
    // Executes a block only when the condition is true.
    // ------------------------------------------------------------
    static void ifStatement() {
        section("1. IF STATEMENT");

        int age = 20;

        if (age >= 18) {
            System.out.println("Age is " + age + ": eligible to vote.");
        }
    }

    // ------------------------------------------------------------
    // 2. IF-ELSE STATEMENT
    // Selects one of two paths.
    // ------------------------------------------------------------
    static void ifElseStatement() {
        section("2. IF-ELSE STATEMENT");

        int number = 7;

        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
    }

    // ------------------------------------------------------------
    // 3. IF-ELSE-IF LADDER
    // Checks multiple conditions in order.
    // ------------------------------------------------------------
    static void ifElseIfLadder() {
        section("3. IF-ELSE-IF LADDER");

        int marks = 82;

        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 80) {
            System.out.println("Grade: A");
        } else if (marks >= 70) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else if (marks >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F (Fail)");
        }
    }

    // ------------------------------------------------------------
    // 4. NESTED IF
    // An if statement inside another if statement.
    // ------------------------------------------------------------
    static void nestedIfStatement() {
        section("4. NESTED IF");

        int age = 22;
        boolean hasIdCard = true;

        if (age >= 18) {
            if (hasIdCard) {
                System.out.println("Entry allowed.");
            } else {
                System.out.println("Please show your ID card.");
            }
        } else {
            System.out.println("Entry not allowed: age restriction.");
        }
    }

    // ------------------------------------------------------------
    // 5. TRADITIONAL SWITCH STATEMENT
    // Selects a branch based on a value.
    // ------------------------------------------------------------
    static void traditionalSwitch() {
        section("5. TRADITIONAL SWITCH STATEMENT");

        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }

        System.out.println("Day " + day + " = " + dayName);

        // Fall-through example: multiple cases share one block.
        int month = 2;
        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("Winter season");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Summer season");
                break;
            default:
                System.out.println("Other season");
        }
    }

    // ------------------------------------------------------------
    // 6. SWITCH WITH ARROW LABELS (Java 14+)
    // No fall-through between arrow cases.
    // ------------------------------------------------------------
    static void switchExpressionAndArrowLabels() {
        section("6. SWITCH ARROW LABELS AND SWITCH EXPRESSION");

        int day = 6;

        switch (day) {
            case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
            case 6, 7 -> System.out.println("Weekend");
            default -> System.out.println("Invalid day");
        }

        // Switch expression returns a value.
        String dayType = switch (day) {
            case 1, 2, 3, 4, 5 -> "Working day";
            case 6, 7 -> "Holiday";
            default -> "Invalid";
        };

        System.out.println("Day type = " + dayType);
    }

    // ------------------------------------------------------------
    // 7. WHILE LOOP
    // Checks the condition before each iteration.
    // May execute zero times.
    // ------------------------------------------------------------
    static void whileLoop() {
        section("7. WHILE LOOP");

        int count = 1;

        while (count <= 5) {
            System.out.println("Count = " + count);
            count++;
        }
    }

    // ------------------------------------------------------------
    // 8. DO-WHILE LOOP
    // Executes the body before checking the condition.
    // Always executes at least once.
    // ------------------------------------------------------------
    static void doWhileLoop() {
        section("8. DO-WHILE LOOP");

        int count = 1;

        do {
            System.out.println("Count = " + count);
            count++;
        } while (count <= 5);

        // Demonstration: condition is false initially, but body runs once.
        int value = 10;
        do {
            System.out.println("This executes once even though value is " + value);
        } while (value < 5);
    }

    // ------------------------------------------------------------
    // 9. FOR LOOP
    // Useful when the number of iterations is known.
    // ------------------------------------------------------------
    static void forLoop() {
        section("9. FOR LOOP");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        // Count backwards.
        for (int i = 5; i >= 1; i--) {
            System.out.println("Countdown: " + i);
        }

        // Multiple initialization/update expressions.
        for (int i = 1, j = 10; i <= 5; i++, j--) {
            System.out.println("i = " + i + ", j = " + j);
        }
    }

    // ------------------------------------------------------------
    // 10. ENHANCED FOR LOOP (FOR-EACH)
    // Iterates over arrays or Iterable collections.
    // ------------------------------------------------------------
    static void enhancedForLoop() {
        section("10. ENHANCED FOR LOOP");

        String[] languages = {"Java", "Python", "JavaScript", "Go"};

        for (String language : languages) {
            System.out.println("Language: " + language);
        }

        int[] marks = {75, 82, 91, 68};
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        System.out.println("Total marks = " + total);
    }

    // ------------------------------------------------------------
    // 11. NESTED LOOPS
    // A loop inside another loop.
    // ------------------------------------------------------------
    static void nestedLoops() {
        section("11. NESTED LOOPS");

        // Multiplication table from 1 to 3.
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 3; column++) {
                System.out.print((row * column) + "\t");
            }
            System.out.println();
        }

        // Simple star pattern.
        for (int row = 1; row <= 4; row++) {
            for (int column = 1; column <= row; column++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // ------------------------------------------------------------
    // 12. BREAK STATEMENT
    // Immediately exits the nearest loop or switch.
    // ------------------------------------------------------------
    static void breakStatement() {
        section("12. BREAK STATEMENT");

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Breaking when i = 5");
                break;
            }
            System.out.println("i = " + i);
        }

        System.out.println("Loop ended.");
    }

    // ------------------------------------------------------------
    // 13. CONTINUE STATEMENT
    // Skips the rest of the current iteration and moves to next.
    // ------------------------------------------------------------
    static void continueStatement() {
        section("13. CONTINUE STATEMENT");

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Skipping 3");
                continue;
            }
            System.out.println("i = " + i);
        }
    }

    // ------------------------------------------------------------
    // 14. RETURN STATEMENT
    // Exits a method; may return a value.
    // ------------------------------------------------------------
    static void returnStatementDemo() {
        section("14. RETURN STATEMENT");

        System.out.println("Is 10 positive? " + isPositive(10));
        System.out.println("Is -4 positive? " + isPositive(-4));

        printUntilThree(1);
        System.out.println("Returned to the calling method.");
    }

    static boolean isPositive(int number) {
        if (number > 0) {
            return true;
        }
        return false;
    }

    static void printUntilThree(int start) {
        for (int i = start; i <= 5; i++) {
            if (i == 3) {
                System.out.println("Returning from method at i = 3");
                return;
            }
            System.out.println("i = " + i);
        }
    }

    // ------------------------------------------------------------
    // 15. LABELED BREAK
    // Exits an outer loop from inside a nested loop.
    // ------------------------------------------------------------
    static void labeledBreak() {
        section("15. LABELED BREAK");

        outer:
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 3; column++) {
                if (row == 2 && column == 2) {
                    System.out.println("Breaking out of both loops.");
                    break outer;
                }
                System.out.println("row = " + row + ", column = " + column);
            }
        }
    }

    // ------------------------------------------------------------
    // 16. LABELED CONTINUE
    // Skips to the next iteration of a labeled outer loop.
    // ------------------------------------------------------------
    static void labeledContinue() {
        section("16. LABELED CONTINUE");

        outer:
        for (int row = 1; row <= 3; row++) {
            for (int column = 1; column <= 3; column++) {
                if (column == 2) {
                    continue outer;
                }
                System.out.println("row = " + row + ", column = " + column);
            }
        }
    }

    // ------------------------------------------------------------
    // 17. EXCEPTION CONTROL FLOW
    // try/catch/finally affects the flow when an exception occurs.
    // ------------------------------------------------------------
    static void exceptionControlFlow() {
        section("17. EXCEPTION CONTROL FLOW: TRY-CATCH-FINALLY");

        try {
            int result = 10 / 0;
            System.out.println("Result = " + result); // Not reached
        } catch (ArithmeticException exception) {
            System.out.println("Caught exception: " + exception.getMessage());
        } finally {
            System.out.println("Finally block executes.");
        }

        System.out.println("Program continues after exception handling.");
    }

    // Helper method to print section headings.
    static void section(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }
}
