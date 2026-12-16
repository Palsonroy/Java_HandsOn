package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ThirdHighestNumber {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(1,2,3,2,4,5,6,7,8,8);
        Integer result = num.stream().distinct().sorted(Comparator.reverseOrder())
                .skip(2)
                .findFirst()
                .orElse(-1);
        System.out.println(result);
    }
}
