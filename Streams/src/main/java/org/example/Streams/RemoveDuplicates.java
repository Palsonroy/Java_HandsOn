package Streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class RemoveDuplicates {
    public static void main(String[] args) {

        List<Integer> num= Arrays.asList(0,1,2,2,8,8);

       // num.stream().distinct().forEach(s-> System.out.println(s));

        HashSet<Integer> set = new HashSet<>();
        num.stream().filter(set::add).toList().forEach(System.out::println);

    }
}
