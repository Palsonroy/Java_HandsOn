package org.dsa.arrays;

import java.util.Arrays;

public class SumOfConNumbersUsingSlidingWindow {

    public static int[] movingSum(int[] arr, int k){

        //input validation
        if(arr==null || k<=0 || k>arr.length){
            return new int[0];
        }

        //total number of consecutive windows= arr.length - k +1
        int[] result= new int[arr.length - k +1];


        int windowSum=0;

        // calculate the sum of first window

        for(int i=0; i<k; i++){
            windowSum+=arr[i];

        }
        //store the first window sum at index 0
        result[0]=windowSum;


        // calculate the sum of remaining windows
        for( int i=k; i<arr.length; i++){
            //subtract the element that is leaving the window and add the element entering the window.
            windowSum= windowSum -arr [i-k] + arr[i];

            result[i-k+1]=windowSum;
        }
        return result;
    }


    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int[] result = movingSum(arr, k);
        System.out.println(Arrays.toString(result));

    }
}
