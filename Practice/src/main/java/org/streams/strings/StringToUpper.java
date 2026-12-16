package org.streams.strings;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringToUpper {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("Palson","Rahul","Naveen");

        //USING COLLECT
        List<String> sorted = str.stream().map(n -> n.toUpperCase()).sorted()
                .collect(Collectors.toList());
        System.out.println(sorted);

        //USING LAMBDA:
        str.stream().map(n -> n.toUpperCase()).sorted()
                .forEach(str1-> System.out.println(str1));

        //USING METHOD REFERENCE
        str.stream().map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);

    }
}