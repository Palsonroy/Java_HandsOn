package org.streams.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareOfInteger {
    public static void main(String[] args) {
        //list of integer
        List<Integer> list = Arrays.asList(2, 4, 6, 8);
        list.stream()
                .map(num -> num * num).toList()
                .forEach(System.out::println);

        System.out.println();
        //int array
        int[] arr = new int[]{2, 4, 6, 8};
        Arrays.stream(arr)
                .mapToObj(num-> num*num).toList()
                .forEach(System.out::println);
    }
}
