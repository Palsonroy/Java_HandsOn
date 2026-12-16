package arrays;

public class SecondSmallest {
    public static void main(String[] args) {
//        int arr[]={2,6,7,3,6,7};
//         int smallest=arr[0];
//         int secSmallest= 100 ; //take INT_MAX;
//        // to find smallest number
//        for ( int i =1; i< arr.length; i++){
//            if (arr[i] > smallest){
//                secSmallest=smallest;
//                smallest=arr[i];
//            }
//            // the second smallest number will not be equal to the smallest  and should be smaller than secsmallest
//            else if(arr[i] != smallest && arr[i]<secSmallest){
//                secSmallest=arr[i];
//            }
//        }
//        System.out.println(secSmallest);
//    }
//}


        int arr[]= {7,5,3,9};
        int smallest=arr[0];
        int secSmallest=100;
        for(int i = 1; i< arr.length;i++){
            if(arr[i] > smallest){
                secSmallest=smallest;
                smallest=arr[i];

            }
            if(arr[i] != smallest && arr[i] <secSmallest){
                secSmallest=arr[i];
            }
        }
        System.out.println(secSmallest);
    }
}
