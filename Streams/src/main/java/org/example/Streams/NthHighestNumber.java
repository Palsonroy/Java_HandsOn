package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class NthHighestNumber {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(5,10,13,14);
        long n=2;
        Integer i = num.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(n-1)
                .findFirst()
                .orElse(-1);

        System.out.println(i);
    }
}
