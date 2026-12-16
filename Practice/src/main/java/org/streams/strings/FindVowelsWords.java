package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindVowelsWords {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("dry","cry","apple","banana","kiwi");
        list.stream()
                .filter(x -> x.matches(".*[aeiou].*"))
                        .forEach(System.out::println);

    }
}
