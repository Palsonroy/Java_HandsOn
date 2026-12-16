package Streams;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MargeUnsortedArrays {

    public static void main(String[] args) {
        int[] a= new int[]{1,2,4,5};
        int[] b= new int[]{6,7,8,9};
        int[] merged = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).toArray();
        System.out.println(Arrays.toString(merged));

        int[] array = Stream.concat(Arrays.stream(a).boxed(), Arrays.stream(b).boxed())
                .mapToInt(n -> n)
                .toArray();
        System.out.println(Arrays.toString(array));
    }
}
