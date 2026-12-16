package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostRepeatedNumber {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(5,10,13,14,5);
        num.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(n-> n.getValue() > 1)
                .forEach(System.out::println);

       num.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(n-> n.getValue() > 1)
               .map(n-> n.getKey())
               .forEach(System.out::println);

    }
}
