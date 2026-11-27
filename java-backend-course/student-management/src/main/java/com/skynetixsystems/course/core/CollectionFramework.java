package com.skynetixsystems.course.core; /**
 * JAVA COLLECTION FRAMEWORK - Java 17
 * Covers: List, Set, Queue, Map, iteration, sorting, and choosing collections.
 * Run: javac CollectionFramework.java && java CollectionFramework
 */
import java.util.*;

public class CollectionFramework {
    public static void main(String[] args) {
        // List: ordered, allows duplicates
        List<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Ravi");
        names.add("Asha");
        System.out.println("List: " + names);
        names.set(1, "Neha");
        System.out.println("Updated list: " + names);

        // Set: unique elements
        Set<String> cities = new LinkedHashSet<>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Pune");
        System.out.println("Set: " + cities);

        // Queue: commonly processes elements in FIFO order
        Queue<String> jobs = new ArrayDeque<>();
        jobs.offer("Build");
        jobs.offer("Test");
        jobs.offer("Deploy");
        System.out.println("Next job: " + jobs.peek());
        while (!jobs.isEmpty()) System.out.println("Processing: " + jobs.poll());

        // Map: key-value pairs; keys are unique
        Map<Integer, String> employees = new HashMap<>();
        employees.put(101, "Aarav");
        employees.put(102, "Meera");
        employees.put(101, "Aarav Updated"); // replaces value for key 101
        System.out.println("Map: " + employees);
        employees.forEach((id, name) -> System.out.println(id + " => " + name));

        // Sorting a list
        List<Integer> marks = new ArrayList<>(List.of(70, 95, 80, 65));
        Collections.sort(marks);
        System.out.println("Ascending: " + marks);
        marks.sort(Comparator.reverseOrder());
        System.out.println("Descending: " + marks);

        // Iterator supports safe removal during iteration
        Iterator<String> iterator = new ArrayList<>(List.of("A", "B", "C")).iterator();
        while (iterator.hasNext()) {
            String value = iterator.next();
            if (value.equals("B")) iterator.remove();
        }
        System.out.println("Iterator removal completed.");
    }
}
