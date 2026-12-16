package org.corejava;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class SortArray {
    public static void main(String[] args) {
        Integer arr[] = new Integer[]{5, 3, 8, 1, 2};
        // Sort in ascending order
        //Arrays.sort(arr);
        // Sort in descending order
        Arrays.sort(arr,Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr,(a,b) -> b-a);
        System.out.println(Arrays.toString(arr));
    }
}
