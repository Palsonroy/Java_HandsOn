package org.streams.strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReverseEachWord {
    public static void main(String[] args) {
        List<String> lst= Arrays.asList("palson","akhil","hemanth");
        lst.stream().map(str->new StringBuilder(str)
                .reverse()).forEach(System.out::println);
    }
}
