package com.skynetixsystems.course.core;


/**
 * Arrays.java
 *
 * A beginner-friendly, runnable guide to Java arrays.
 * Compatible with Java 17.
 *
 * Run:
 *   javac Arrays.java
 *   java Arrays
 */
public class ArraysExample {

    public static void main(String[] args) {
        section("1. Declaring and creating arrays");
        declaringAndCreatingArrays();

        section("2. Initializing arrays");
        initializingArrays();

        section("3. Accessing and updating elements");
        accessingAndUpdatingElements();

        section("4. Traversing arrays");
        traversingArrays();

        section("5. Using loops with arrays");
        loopsWithArrays();

        section("6. Common array operations");
        commonArrayOperations();

        section("7. Searching in arrays");
        searchingArrays();

        section("8. Sorting arrays");
        sortingArrays();

        section("9. Copying arrays");
        copyingArrays();

        section("10. Multidimensional arrays (2D)");
        twoDimensionalArrays();

        section("11. Jagged arrays");
        jaggedArrays();

        section("12. Arrays of Strings and objects");
        stringAndObjectArrays();

        section("13. Varargs (variable-length arguments)");
        varargsExample();

        section("14. Common mistakes and safe practices");
        commonMistakesAndSafePractices();

        System.out.println("\nAll array examples completed.");
    }

    private static void declaringAndCreatingArrays() {
        int[] numbers;                 // Declaration
        numbers = new int[5];          // Creation: five integers, initially 0
        System.out.println("Default values: " + java.util.Arrays.toString(numbers));

        String[] names = new String[3]; // Reference array; default values are null
        System.out.println("Default String values: " + java.util.Arrays.toString(names));
    }

    private static void initializingArrays() {
        int[] marks = {85, 92, 78, 90, 88};
        String[] fruits = {"Apple", "Banana", "Mango"};

        // Alternative initialization syntax
        int[] scores = new int[]{70, 80, 90};

        System.out.println("Marks: " + java.util.Arrays.toString(marks));
        System.out.println("Fruits: " + java.util.Arrays.toString(fruits));
        System.out.println("Scores: " + java.util.Arrays.toString(scores));
    }

    private static void accessingAndUpdatingElements() {
        int[] values = {10, 20, 30, 40};

        System.out.println("First element: " + values[0]);
        System.out.println("Last element: " + values[values.length - 1]);

        values[1] = 25; // Update the second element
        System.out.println("After update: " + java.util.Arrays.toString(values));
        System.out.println("Array length: " + values.length);
    }

    private static void traversingArrays() {
        int[] numbers = {5, 10, 15, 20};

        System.out.println("Using a traditional for loop:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + " -> " + numbers[i]);
        }

        System.out.println("Using an enhanced for loop:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }

    private static void loopsWithArrays() {
        int[] numbers = {2, 4, 6, 8, 10};
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        int evenCount = 0;
        for (int number : numbers) {
            if (number % 2 == 0) {
                evenCount++;
            }
        }
        System.out.println("Even numbers count: " + evenCount);
    }

    private static void commonArrayOperations() {
        int[] numbers = {12, 5, 30, 7, 18};

        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int number : numbers) {
            if (number < minimum) minimum = number;
            if (number > maximum) maximum = number;
        }

        System.out.println("Minimum: " + minimum);
        System.out.println("Maximum: " + maximum);

        // Reverse an array in place
        int[] reverse = {1, 2, 3, 4, 5};
        for (int left = 0, right = reverse.length - 1; left < right; left++, right--) {
            int temp = reverse[left];
            reverse[left] = reverse[right];
            reverse[right] = temp;
        }
        System.out.println("Reversed: " + java.util.Arrays.toString(reverse));
    }

    private static void searchingArrays() {
        int[] numbers = {11, 22, 33, 44, 55};
        int target = 33;
        int foundIndex = -1;

        // Linear search
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex >= 0) {
            System.out.println(target + " found at index " + foundIndex);
        } else {
            System.out.println(target + " not found");
        }

        // Binary search requires the array to be sorted
        int[] sorted = {10, 20, 30, 40, 50, 60};
        int index = java.util.Arrays.binarySearch(sorted, 40);
        System.out.println("Binary search result for 40: index " + index);
    }

    private static void sortingArrays() {
        int[] numbers = {40, 10, 50, 20, 30};

        java.util.Arrays.sort(numbers);
        System.out.println("Ascending order: " + java.util.Arrays.toString(numbers));

        // Descending order for primitive int arrays: sort then reverse
        for (int left = 0, right = numbers.length - 1; left < right; left++, right--) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;
        }
        System.out.println("Descending order: " + java.util.Arrays.toString(numbers));
    }

    private static void copyingArrays() {
        int[] original = {1, 2, 3};

        // A reference assignment does NOT create a new array
        int[] sameArray = original;
        sameArray[0] = 99;
        System.out.println("Original after reference assignment: " + java.util.Arrays.toString(original));

        // Create an independent copy
        int[] copy = java.util.Arrays.copyOf(original, original.length);
        copy[0] = 100;
        System.out.println("Original: " + java.util.Arrays.toString(original));
        System.out.println("Independent copy: " + java.util.Arrays.toString(copy));

        // Copy a range: from index 0 (inclusive) to index 2 (exclusive)
        int[] partialCopy = java.util.Arrays.copyOfRange(original, 0, 2);
        System.out.println("Partial copy: " + java.util.Arrays.toString(partialCopy));
    }

    private static void twoDimensionalArrays() {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Element at row 1, column 2: " + matrix[1][2]);

        System.out.println("Matrix:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }

        int total = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                total += value;
            }
        }
        System.out.println("Matrix total: " + total);
    }

    private static void jaggedArrays() {
        // Rows can have different lengths
        int[][] jagged = {
            {1, 2},
            {3, 4, 5},
            {6}
        };

        for (int row = 0; row < jagged.length; row++) {
            System.out.println("Row " + row + ": " + java.util.Arrays.toString(jagged[row]));
        }
    }

    private static void stringAndObjectArrays() {
        String[] students = {"Asha", "Ravi", "Neha"};
        System.out.println("Students: " + java.util.Arrays.toString(students));

        // Arrays can store object references
        Student[] studentRecords = {
            new Student("Asha", 85),
            new Student("Ravi", 92),
            new Student("Neha", 78)
        };

        for (Student student : studentRecords) {
            System.out.println(student);
        }
    }

    private static void varargsExample() {
        // Varargs are received as an array inside the method
        System.out.println("Sum of 1, 2, 3: " + sum(1, 2, 3));
        System.out.println("Sum of 10, 20: " + sum(10, 20));
        System.out.println("Sum of no values: " + sum());
    }

    private static int sum(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    private static void commonMistakesAndSafePractices() {
        int[] values = {10, 20, 30};

        // Valid indexes are 0 through length - 1
        System.out.println("Last valid index: " + (values.length - 1));

        // Check for null before accessing an array reference
        int[] possiblyNull = null;
        if (possiblyNull != null) {
            System.out.println(possiblyNull.length);
        } else {
            System.out.println("Array reference is null; cannot access its length.");
        }

        // Use Arrays.equals for content comparison, not ==
        int[] first = {1, 2, 3};
        int[] second = {1, 2, 3};
        System.out.println("first == second: " + (first == second));
        System.out.println("java.util.Arrays.equals(first, second): " + java.util.Arrays.equals(first, second));

        // Arrays are fixed in length after creation
        System.out.println("Array length is fixed: " + values.length);
    }

    private static void section(String title) {
        System.out.println("\n==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }

    private static class Student {
        private final String name;
        private final int marks;

        private Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', marks=" + marks + "}";
        }
    }
}
