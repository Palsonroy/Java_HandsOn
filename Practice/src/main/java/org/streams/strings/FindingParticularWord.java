package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindingParticularWord {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("apple", "grapes", "kiwi");

        // finding a word containing "w"
        List<String> list = str.stream().filter(n -> n.contains("w")).collect(Collectors.toList());
        System.out.println(list);

        str.stream().filter(n -> n.contains("a")).forEach(System.out::println);

        // REMOVING A WORD STARTING WITH a
        str.stream().filter(n->!n.startsWith("a"))
                .forEach(System.out::println);
    }





}

