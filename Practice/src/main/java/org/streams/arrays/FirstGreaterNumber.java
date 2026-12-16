package org.streams.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class FirstGreaterNumber {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(50,55,60,65,70);
        Optional<Integer> first = list.stream().filter(num -> num > 50).findFirst();
        first.ifPresent(System.out::println);

        int[] arr=new int[]{50,55,60,65,70};
        OptionalInt first1 = Arrays.stream(arr).filter(num -> num > 50).findFirst();
        first1.ifPresent(System.out::println);
    }
}
