package org.streams.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EvenOdd {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(12,21,43,23,55,33,66,86,97);
        nums.stream().filter(n-> n%2==0).toList()
                .forEach(System.out::println);
        System.out.println();

        //for int of arrays
        int[] arr= new int[]{12,21,43,23,55,33,66,86,97};
        Arrays.stream(arr)
                .filter(x-> x%2==0).forEach(System.out::println);

    }
}
