package org.Streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// Complexity: O(n) average.

public class DuplicateElementInList {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 3, 5);
        Set<Integer> duplicates= new HashSet<>();
        Set<Integer> collect = numbers.stream()
                .filter(n -> !duplicates.add(n))
                .collect(Collectors.toSet());
        System.out.println(collect);

        Set<Integer> dup= new HashSet<>();
        int[] arr = {1,2,3,5,6,4,3};
        Arrays.stream(arr).filter(n-> !dup.add(n))
                .forEach(System.out::println);
    }
}
