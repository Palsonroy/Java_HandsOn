package org.streams.strings;

import java.util.*;
import java.util.stream.Collectors;

public class FindingFirstElement {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("apple","banana","apple","banana","kiwi","pipeapple","papaya");
        List<String> p = str.stream().filter(n -> n.startsWith("p"))
                .findFirst().stream().collect(Collectors.toList());
        System.out.println(p);

        //find first duplicate word
        String str1 = str.stream().filter(n -> Collections.frequency(str, n) > 1)
                .findFirst().orElse(null);

        System.out.println(str1);

    }
}
