package org.dsa.arrays;

/**
 Time complexity: O(n)
 Space complexity: O(1)
 */

public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
      int largest= arr[0];
      for(int i=1; i<arr.length;i++){
          if(arr[i]>largest)
                largest=arr[i];
      }
        System.out.println("Largest element in the array is: " + largest);
    }

}
