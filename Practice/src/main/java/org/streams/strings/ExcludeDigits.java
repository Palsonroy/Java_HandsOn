package org.streams.strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExcludeDigits {
    public static void main(String[] args) {
        List<String> lst= Arrays.asList("palsonroy","123","gmail");
        lst.stream().filter(str->!str.matches(".*[0-9].*")).forEach(System.out::println);
    }
}
