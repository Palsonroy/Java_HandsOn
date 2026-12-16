package Streams;

import java.util.Arrays;
import java.util.List;

public class StringToUppercase {
    public static void main(String[] args) {

        List<String> str= Arrays.asList("palson");
        str.stream().map(String::toUpperCase).forEach(System.out::println);

    }
}