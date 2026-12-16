package org.streams.strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortStringBasedOnLength {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("lion","tiger","zebra","ox");
        //Ascending
        str.stream().sorted(String::compareTo).forEach(System.out::println);
        //Desc
        str.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        str.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);
        str.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
    }
}
