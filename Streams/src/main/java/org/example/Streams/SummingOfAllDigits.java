package Streams;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SummingOfAllDigits {
    public static void main(String[] args) {
        int num= 12345;
        int sum = Arrays.stream(String.valueOf(num).split("")).mapToInt(Integer::parseInt).sum();
        System.out.println(sum);
    }
}
