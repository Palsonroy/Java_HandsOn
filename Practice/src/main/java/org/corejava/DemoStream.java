package org.corejava;

import java.util.Arrays;
import java.util.List;

public class DemoStream {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("John","Jane","Jack","Doe");

        names.stream().filter(name->name.startsWith("a")).forEach(System.out::println);
    }
}
