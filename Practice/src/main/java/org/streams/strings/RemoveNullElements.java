package org.streams.strings;

import java.util.Arrays;
import java.util.List;

public class RemoveNullElements {
    public static void main(String[] args) {
        List<String> lst = Arrays.asList("palson", "null", null, "akhil", null,"");
        lst.stream()
                .filter(str -> str != null && (!lst.isEmpty())).forEach(System.out::println);
    }
}
