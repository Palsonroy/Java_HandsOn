package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GetTopThreeElements {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(1,2,3,2,4,5,6,7,8,8);
        num.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(System.out::println);
    }
}
