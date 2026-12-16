package org.streams.arrays;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr={1,2,2,4,5,6,7,9};
        Set<Integer> collect = Arrays.stream(arr).boxed()
                .collect(Collectors.toSet());
        System.out.println(collect);
        IntStream intStream = IntStream.rangeClosed(1, 9)
                .filter(i -> !collect.contains(i));
        System.out.println(Arrays.toString(intStream.toArray()));

    }
}
