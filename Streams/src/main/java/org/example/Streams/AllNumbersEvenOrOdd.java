package Streams;

import java.util.Arrays;
import java.util.List;

public class AllNumbersEvenOrOdd {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(2,2,4,6,8,8);
        boolean result = num.stream().allMatch(n -> n % 2 == 0);
        if (result) {
            System.out.println("All numbers are even");
        } else {
            System.out.println("All numbers are not even");
        }
    }
}
