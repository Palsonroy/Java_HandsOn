package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LengthOfEachWord {
    public static void main(String[] args) {
        List<String> lst= Arrays.asList("Palson","akhil","RaviKumar");
        Map<String, Integer> collect = lst.stream()
                .collect(Collectors.toMap(word -> word, String::length));
        System.out.println(collect);

        //without key
        lst.stream().map(str->str.length()).sorted().forEach(System.out::println);

    }
}
