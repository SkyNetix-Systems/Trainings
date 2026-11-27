package com.skynetixsystems.course.core; /**
 * JAVA STREAM API - Java 17
 * Covers: stream creation, filter, map, sorted, distinct, limit,
 * reduce, collect, groupingBy, partitioningBy, and primitive streams.
 * Run: javac StreamAPI.java && java StreamAPI
 *
 * A Stream pipeline does not store data. Intermediate operations are lazy;
 * a terminal operation triggers processing. A stream should not be reused.
 */
import java.util.*;
import java.util.Arrays;
import java.util.stream.*;

public class StreamAPI {
    public static void main(String[] args) {
        List<String> names = List.of("Asha", "Ravi", "Anaya", "Rohan", "Asha");

        // 1. filter + forEach
        System.out.println("Names beginning with A:");
        names.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println);

        // 2. map transforms each element
        List<Integer> lengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println("Name lengths: " + lengths);

        // 3. distinct, sorted, limit
        List<String> uniqueSorted = names.stream()
                .distinct()
                .sorted()
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("Unique, sorted, first 3: " + uniqueSorted);

        // 4. reduce combines elements into one result
        int totalLength = names.stream()
                .map(String::length)
                .reduce(0, Integer::sum);
        System.out.println("Total characters: " + totalLength);

        // 5. Numeric stream operations
        int[] numbers = {5, 10, 15, 20, 25};
        IntSummaryStatistics stats = java.util.Arrays.stream(numbers).summaryStatistics();
        System.out.println("Count=" + stats.getCount()
                + ", sum=" + stats.getSum()
                + ", average=" + stats.getAverage()
                + ", max=" + stats.getMax());

        // 6. Grouping: classify words by length
        Map<Integer, List<String>> byLength = names.stream()
                .distinct()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + byLength);

        // 7. Partitioning: split into two groups based on a predicate
        Map<Boolean, List<Integer>> evenOdd = java.util.Arrays.stream(numbers).boxed()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Even/odd: " + evenOdd);

        // 8. anyMatch, allMatch, noneMatch
        System.out.println("Any number > 20? " + java.util.Arrays.stream(numbers).anyMatch(n -> n > 20));
        System.out.println("All positive? " + java.util.Arrays.stream(numbers).allMatch(n -> n > 0));
        System.out.println("No negative values? " + Arrays.stream(numbers).noneMatch(n -> n < 0));

        // 9. flatMap flattens nested collections into one stream
        List<List<String>> teams = List.of(List.of("Asha", "Ravi"), List.of("Neha", "Ishan"));
        List<String> allMembers = teams.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
        System.out.println("All team members: " + allMembers);
    }
}
