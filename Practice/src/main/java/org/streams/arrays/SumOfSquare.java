package org.streams.arrays;

import java.util.Arrays;
import java.util.List;

public class SumOfSquare {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(2, 4, 6, 8);
        int sum = list.stream().map(num -> num * num).mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        int sum2 = list.stream().mapToInt(n -> n * n).sum();
        System.out.println(sum2);

        int[] arr = new int[]{2, 4, 6, 8};
        int sum1 = Arrays.stream(arr).boxed().mapToInt(n -> n * n).sum();
        System.out.println(sum1);
    }
}
