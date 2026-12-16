package org.streams.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondLargetNumberAndSecondSmallestNumber {
    public static void main(String[] args) {
        //secongLargest Number
        List<Integer> list= Arrays.asList(11,22,33,44,55);
        Optional<Integer> first = list.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
             first.ifPresent(System.out::println);

        //smallestNumber
        Optional<Integer> first2 = list.stream().sorted().skip(1).findFirst();
        first2.ifPresent(num->System.out.println("Second smallest : "+ first2.get()));

        System.out.println();
        int[] arr= new int[] {11,22,33,44};
        //SecondLargestNumber
        Optional<Integer> first1 = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        first1.ifPresent(System.out::println);

        //smallestNumber
        Optional<Integer> first3 = Arrays.stream(arr)
                .boxed()
                .sorted()
                .skip(1)
                .findFirst();
        first3.ifPresent(frt-> System.out.println("second smallest : "+ first3.get()));
    }
}
