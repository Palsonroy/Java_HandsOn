package Streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GetDuplicates {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(1,1,8,7,8);
        HashSet<Integer> set= new HashSet<>();
        List<Integer> result=num.stream().filter(i-> !set.add(i)).collect(Collectors.toList());
        System.out.println(result);
//Without Set
        List<Integer> list = num.stream()
                .collect(Collectors.groupingBy(n -> n, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(n -> n.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(list);

    }
}
