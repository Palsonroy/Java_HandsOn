package org.streams.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class SumAvg {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(11,21,23,43,54,66,87);
        int sum = nums.stream()
                .mapToInt(num -> num).sum();
        System.out.println(sum);
        int sum1 = nums.stream()
                .mapToInt(Integer::intValue).sum();
        System.out.println(sum1);

        Integer i = nums.stream().reduce(Integer::sum).orElse(null);
        System.out.println(i);

        int[] intArr= new int[]{11,21,23,43,54,66,87};
        int sum2 = Arrays.stream(intArr).sum();
        System.out.println(sum2);

        //Average
        double v = nums.stream()
                .mapToInt(num -> num).average().orElse(0);
        System.out.println(v);

        double v1 = Arrays.stream(intArr).average().orElse(0.0);
        System.out.println(v1);

    }

}
