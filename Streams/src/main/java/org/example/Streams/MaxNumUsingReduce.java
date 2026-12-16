package Streams;

import java.util.Arrays;
import java.util.List;

public class MaxNumUsingReduce {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(5,10,13,14);
        Integer reduce = num.stream().reduce( (a, b) -> a > b ? a : b).get();
        System.out.println(reduce);

        Integer i = num.stream().reduce(Integer::max).get();
        System.out.println(i);

        //List of strings
        List<String> words= Arrays.asList("palson","roy","mittagadapala");
        String s = words.stream().reduce((a, b) -> a.length() > b.length() ? a : b).get();
        System.out.println(s);
    }
}
