package arrays;
//second largest element from the array
public class SecondLargest {
    public static void main(String[] args) {
//        int arr[]= {9,5,3,6,2,8};
//        int largest=arr[0];
//        int secLargest=-1;
//        //to find the largest number
//        for (int i =1; i <arr.length;i++){
//            if(arr[i]>largest){
//                secLargest=largest;
//                largest=arr[i];
//            }
//            //second element should be less than largest and greater than secondLargest variable
//            else if(arr[i]<largest && arr[i] > secLargest){
//                secLargest=arr[i];
//            }
//        }
//        System.out.println(secLargest);
//    }
// }

        int arr[] ={2,5,3,5,2,6,8,9};
        int largest= arr[0];
        int secLargest=-1;
        for(int i=1; i<arr.length;i++){
            if(arr[i] > largest){
                secLargest=largest;
                largest=arr[i];

            }
            if(arr[i] <largest && arr[i]> secLargest){
                secLargest=arr[i];
            }
        }
        System.out.println(secLargest);


    }
}
