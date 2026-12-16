package org.Streams;

import java.util.Arrays;
import java.util.Comparator;

public class LongestString {
    public static void main(String[] args) {
        String str = "Java is a programming language";
        String s = Arrays.stream(str.split(" "))
                .max(Comparator.comparingInt(String::length)).orElse(" ");
        System.out.println(s);

        String longest=" ";
        for(String word : str.split(" ")){
            if(word.length() > longest.length()){
                longest=word;
            }
        }
        System.out.println(longest);
    }
}

