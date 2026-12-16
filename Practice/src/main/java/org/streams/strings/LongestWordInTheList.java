package org.streams.strings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LongestWordInTheList {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("apple","banana","strawberry","kiwi");

        String s = list.stream()
                .max(Comparator.comparing(String::length)).orElseThrow(null);

        System.out.println(s);

        }

    }

