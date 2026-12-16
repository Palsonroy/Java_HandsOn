package org.streams.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.OptionalInt;

public class MaxValue {
    public static void main(String[] args) {
        //for list of integers
        List<Integer> list= Arrays.asList(12,32,43,11,45,65,34);
        OptionalInt max1 = list.stream()
                .mapToInt(n -> n)
                .max();
        max1.ifPresent(System.out::println);

        Integer i = list.stream()
                .max(Comparator.comparing(Integer::intValue)).get();
        System.out.println(i);

        //MINIMUM
        List<Integer> min = Arrays.asList(12,32,43,11,45,65,34);
        Integer minimumValue = min.stream().min(Comparator.comparing(Integer::intValue)).get();
        System.out.println("minimumValue :" + minimumValue);

        int mini = min.stream().mapToInt(Integer::intValue).min().getAsInt();
        System.out.println("minimumValue :" +mini);

        //for int array
        int[] intArr= new int[]{12,32,43,11,45,65,34};
        OptionalInt max = Arrays.stream(intArr).max();
        max.ifPresent(System.out::println);

        //MINIMUM
        OptionalInt min1 = Arrays.stream(intArr).min();
        min1.ifPresent(num-> System.out.println("minimum: " + num));
    }
}
