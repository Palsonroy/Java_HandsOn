package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MaxNumber {
    public static void main(String[] args) {
              List<Integer> num= Arrays.asList(1,2,3,2,4,5,6,7,8,8);
              // to find min value in the list use min function with comparator.naturalOrder()
        // and orElse(0) to handle empty list
        int number=num.stream().min(Comparator.naturalOrder()).orElse(0);
        System.out.println("min value : " +number);

        // to find min value in the list use max function with comparator.naturalOrder()
        // and orElse(0) to handle empty list
      int number1=  num.stream().max(Comparator.naturalOrder()).orElse(0);
        System.out.println("max value : " + number1);
    }
}

