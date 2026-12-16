package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class LongestWord {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("telugu", "malayalam", "hindi");
        str.stream().collect(Collectors.groupingBy(String::length))
                .entrySet()
                .stream()
                .max((e1,e2)-> Integer.compare(e1.getKey(), e2.getKey()))
                .ifPresent(System.out::println);

        str.stream().max(Comparator.comparing(String::length)).ifPresent(System.out::println);

    }
}
