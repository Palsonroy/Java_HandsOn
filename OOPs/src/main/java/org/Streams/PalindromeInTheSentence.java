package org.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PalindromeInTheSentence {
    public static void main(String[] args) {
        String sentence="madam speaks malayalam and level coding";
        List<String> result=Arrays.stream(sentence.split(" "))
                .filter(word -> word.contentEquals(new StringBuilder(word).reverse())).toList();
        System.out.println(result);
    }
}
