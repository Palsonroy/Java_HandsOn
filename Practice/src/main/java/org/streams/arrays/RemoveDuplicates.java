package org.streams.arrays;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> intList= Arrays.asList(11,12,23,43,54,66,23,11);
        intList.stream().distinct().forEach(System.out::println);

        System.out.println();
        //int array
        int[] num=new int[] {11,12,23,43,54,66,23,11};
        Arrays.stream(num).distinct().forEach(System.out::println);
    }
}
