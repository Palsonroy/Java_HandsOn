package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class GroupingWithVowels {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("dry","cry","apple","banana","kiwi");
        Map<Boolean, List<String>> collect = list.stream()
                .collect(Collectors.groupingBy(str -> str.matches(".*[aeoiu].*")));
        collect.forEach((key,value)->{
            System.out.println(key +"\t"+ value);
        });
    }
}
