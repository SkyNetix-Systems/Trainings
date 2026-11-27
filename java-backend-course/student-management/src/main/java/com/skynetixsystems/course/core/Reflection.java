package com.skynetixsystems.course.core; /**
 * REFLECTION API - Java 17
 * Covers: Class metadata, constructors, fields, methods, annotations,
 * and invoking a method reflectively.
 * Run: javac Reflection.java && java Reflection
 *
 * Reflection is powerful but should be used selectively: it reduces
 * compile-time guarantees and can make code harder to maintain.
 */
import java.lang.reflect.*;

public class Reflection {
    public static void main(String[] args) {
        try {
            Class<?> type = Employee.class;

            System.out.println("Class name: " + type.getName());
            System.out.println("Simple name: " + type.getSimpleName());

            System.out.println("\nDeclared fields:");
            for (Field field : type.getDeclaredFields()) {
                System.out.println(field.getName() + " : " + field.getType().getSimpleName());
            }

            System.out.println("\nDeclared methods:");
            for (Method method : type.getDeclaredMethods()) {
                System.out.println(method.getName());
            }

            // Obtain an object using its constructor
            Constructor<?> constructor = type.getDeclaredConstructor(String.class, int.class);
            Object employee = constructor.newInstance("Isha", 70000);

            // Invoke a public method
            Method display = type.getMethod("display");
            display.invoke(employee);

            // Access a private field (module/security rules may restrict this in other classes)
            Field salary = type.getDeclaredField("salary");
            salary.setAccessible(true);
            System.out.println("Salary through reflection: " + salary.get(employee));

            // Inspect a runtime annotation
            System.out.println("Annotation present: " + type.isAnnotationPresent(TrainingExample.class));

        } catch (ReflectiveOperationException ex) {
            System.out.println("Reflection error: " + ex.getMessage());
        }
    }
}

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@interface TrainingExample { }

@TrainingExample
class Employee {
    private final String name;
    private final int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Employee: " + name);
    }
}
