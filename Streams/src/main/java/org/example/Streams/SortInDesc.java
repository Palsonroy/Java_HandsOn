package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortInDesc {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(10,1,2,2,8,8);
        List<Integer> list = num.stream().distinct().sorted(Comparator.reverseOrder()).toList();
        System.out.println(list);
    }
}
