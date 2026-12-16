package arrays;

import java.util.Arrays;

public class MovingAllZeroesToTheEnd {
    public static void main(String[] args) {
        int arr[] ={1,2,4,6,7,6,4};
        int temp = 0;
        //step-1: placing non zero elements in temp
        for (int i=0; i<arr.length;i++){
            if(arr[i] !=0){
                temp= arr[i];
            }
        }
        //step-2
        int nz=temp;
        for(int i=0;i<temp;i++){
            arr[i]=temp;
        }
        for(int i=nz;i< arr.length;i++){
            arr[i]=0;
        }

        System.out.println(Arrays.toString(arr));
    }
}
