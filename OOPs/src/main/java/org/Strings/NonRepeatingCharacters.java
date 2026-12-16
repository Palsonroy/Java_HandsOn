package org.Strings;

import java.util.HashMap;
import java.util.Map;

public class NonRepeatingCharacters {
    public static void main(String[] args) {
        String str = "abbbcc";
        Map<Character, Integer> frequency = new HashMap<>();
        for (char ch : str.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
            }
        }

    }
}
