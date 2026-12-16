package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingStringsByFirstLetter {
    public static void main(String[] args) {
        List<String> lst= Arrays.asList("palson","akhil","hemanth","akash","pranay");
        Map<Character, List<String>> collect = lst.stream()
                .collect(Collectors.groupingBy(str -> str.charAt(0)));
        collect.forEach((key,list)->{
            System.out.println(key + "\t" + list);
        });

        //GROUP IT BY LENGTH OF THE STRING
        Map<Integer, List<String>> collect1 = lst.stream().collect(Collectors.groupingBy(String::length));

        collect1.forEach((key,value)->{
            System.out.println(key + "\t" + value);
        });
    }
}
