package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountDemo {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("apple","banana","kiwi","mango","berries","apple","kiwi");
        //using count to count
        long count = str.stream().filter(n -> n.length() > 5)
                .count();
        System.out.println(count);
        //using forEach
        str.stream().filter(n->n.length()>5)
                .forEach(System.out::println);

        //***********REMOVE DUPLICATES**********************************************

        List<String> collect = str.stream().distinct().collect(Collectors.toList());
        System.out.println(collect);

        //using forEach
        str.stream().distinct().forEach(System.out::println);
    }
}
