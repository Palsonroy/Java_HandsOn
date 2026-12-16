package arrays;

public class LargestElement {
    public static void main(String[] args) {


        int arr[] = {2, 4, 6, 1, 7};
        int largest = arr[0];
        for (int i = 0; i < arr.length; i++){
            if(arr[i]>largest){
                largest=arr[i];
            }

        }
        System.out.println(largest);
    }
}

/*
int arr[] ={5,6,4,9,2};
int largest= arr[0];
for (int i=0; i<arr.length;i++){
if(arr[i]>largest){
largest=arr[i];
}
}
System.out.println(largest);

 */
