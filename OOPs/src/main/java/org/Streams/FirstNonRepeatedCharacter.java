package org.Streams;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String str="swiss";
//   Character result=str.chars().mapToObj(c->(char)c)
//               .filter(c-> str.indexOf(c)==  str.lastIndexOf(c))
//               .findFirst()
//               .orElse(null);
//        System.out.println(result);

        LinkedHashMap<Character, Long> count=str.chars().mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap:: new, Collectors.counting()));
        Character nonRepeating= count.entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println("nonRepeating character: "+nonRepeating);

        // Best Approach
        // Using LinkedHashMap to maintain the order of characters and count their frequency

        LinkedHashMap<Character, Long> frequency = str.chars().mapToObj(c -> (char) c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(), LinkedHashMap::new, Collectors.counting()));

        Character repeating = frequency.entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        System.out.println("repeating: " + repeating);

    }


}
