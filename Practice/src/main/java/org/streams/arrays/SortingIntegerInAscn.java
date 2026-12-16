package org.streams.arrays;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingIntegerInAscn {
    public static void main(String[] args) {
        //LIST OF INTEGER
        List<Integer> arr= Arrays.asList(12,32,43,11,45,65,34);
        arr.stream().sorted().forEach(System.out::println);

        System.out.println();
        arr.stream().sorted((a,b)->b-a).forEach(System.out::println);
        arr.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //LIST OF ARRAY
        int[] intArr= new int[]{12,32,43,11,45,65,34};
        Arrays.stream(intArr)// int stream (primitive stream of int) - not objects
                .boxed() // converts to objects because .sorted(Comparator.reverseOrder()) works with objects
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);


    }
}
