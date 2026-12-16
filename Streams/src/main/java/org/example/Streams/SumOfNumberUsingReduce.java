package Streams;

import java.util.Arrays;
import java.util.List;

public class SumOfNumberUsingReduce {
    public static void main(String[] args) {
        List<Integer> num= Arrays.asList(5,10);
       int result= num.stream().reduce(0, (a,b)->a+b);
        System.out.println(result);

        Integer reduce = num.stream().reduce(Integer::sum).get();
        System.out.println(reduce);
    }
}
