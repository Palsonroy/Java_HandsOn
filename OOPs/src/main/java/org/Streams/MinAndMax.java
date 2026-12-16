package org.Streams;

import java.util.Arrays;

public class MinAndMax {
    public static void main(String[] args) {
        int[] arr ={ 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        int i = Arrays.stream(arr).min().orElseThrow();
        int j = Arrays.stream(arr).max().orElseThrow();
        System.out.println("Minimum value: " + i);
        System.out.println("Maximum value: " + j);
    }
}
