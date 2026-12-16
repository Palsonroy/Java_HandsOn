package Streams;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Anagram {
    public static void main(String[] args) {

        String str1 = "RaceCar";
        String str2 = "CarRace";
        String string1 = Stream.of(str1.split(""))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.joining());

        String string2=Stream.of(str2.split(""))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.joining());
        if (string1.equals(string2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");

        }
    }
}
