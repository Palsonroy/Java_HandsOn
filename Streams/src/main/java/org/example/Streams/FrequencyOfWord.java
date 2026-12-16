package Streams;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfWord {
    public static void main(String[] args) {

        String str = "Java is a programming language. Java is also a platform. Java is used for developing applications.";
        Arrays.stream(str.toLowerCase().split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .forEach((k,v)-> System.out.println(k + " : " + v));
    }
}
