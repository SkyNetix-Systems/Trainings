package com.skynetixsystems.course.core;

/**
 * NESTED CLASSES - Java 17
 * Covers: static nested, non-static inner, local, and anonymous classes.
 * Run: javac NestedClasses.java && java NestedClasses
 */
public class NestedClasses {
    private String outerMessage = "Message from outer object";

    // 1. Static nested class: does not need an outer object
    static class StaticNested {
        void show() {
            System.out.println("Static nested class");
        }
    }

    // 2. Inner class: associated with an instance of the outer class
    class Inner {
        void show() {
            System.out.println(outerMessage); // can access outer instance field
        }
    }

    void demonstrateLocalClass() {
        // 3. Local class: declared inside a method
        class Local {
            void show() {
                System.out.println("Local class inside a method");
            }
        }
        new Local().show();
    }

    void demonstrateAnonymousClass() {
        // 4. Anonymous class: one-time implementation without a named class
        Runnable task = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous class implementation running");
            }
        };
        task.run();
    }

    public static void main(String[] args) {
        NestedClasses outer = new NestedClasses();

        StaticNested nested = new StaticNested();
        nested.show();

        Inner inner = outer.new Inner();
        inner.show();

        outer.demonstrateLocalClass();
        outer.demonstrateAnonymousClass();
    }
}
