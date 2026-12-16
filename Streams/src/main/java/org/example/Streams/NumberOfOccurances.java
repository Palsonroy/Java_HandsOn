package Streams;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class NumberOfOccurances {

    public static void main(String[] args) {
        String input = "hindi telugu hindi malayalam telugu";

        Map<String, Long> collect = Arrays.stream(input.split(" "))
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()));
        System.out.println(collect);

    }
}
