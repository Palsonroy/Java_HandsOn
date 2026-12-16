package org.streams.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class EvenOddRange {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(2,4,3,5,6,7,8,9,1);
        IntStream.rangeClosed(1,100)//range(1,100) #100 won't be printed but rangeClosed(1,100) 100 will be printed
                .filter(n->n%2==0)
                .forEach(System.out::println);
    }
}
