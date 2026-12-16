package Streams;

import java.util.Arrays;
import java.util.List;

public class Palindrome {
    public static void main(String[] args) {
        List<String> str= Arrays.asList("telugu","malayalam","hindi");
        List<String> result=str
                .stream()
                .filter(s-> s.toLowerCase().contentEquals(new StringBuilder(s.toLowerCase()).reverse()))
                .toList();

        System.out.println(result);
    }
}
