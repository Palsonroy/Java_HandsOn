package org.Streams;

import java.util.Arrays;
import java.util.HashSet;

//like duplicate character, we can find first repeated character in a string using streams

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String str= "programming";
        HashSet<Character> seen= new HashSet<>();
        Character c1 = str.chars().mapToObj(c -> (char) c)
                .filter(n -> !seen.add(n))
                .findFirst()
                .orElse(null);
        System.out.println(c1);
    }
}
