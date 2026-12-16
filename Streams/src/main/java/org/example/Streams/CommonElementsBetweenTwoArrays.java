package Streams;

import java.util.Arrays;
import java.util.List;

public class CommonElementsBetweenTwoArrays {
    public static void main(String[] args) {
        List<Integer> list1= Arrays.asList(1,2,5,7,3,6);
        List<Integer> list2= Arrays.asList(1,10,25,7,43,6);
        list1.stream().filter(list2::contains).forEach(System.out::println);
    }
}
