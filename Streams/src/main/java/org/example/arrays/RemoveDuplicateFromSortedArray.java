package arrays;
//can solve by using two pointer
public class RemoveDuplicateFromSortedArray {
    static int removeDuplicate(int[] arr) {
        int i =0;
        for (int j =1; j < arr.length;j++){
            if(arr[i] != arr[j]){
                arr[i+1]=arr[j];
                i++;
            }
        }
        return (i+1);
    }
    public static void main(String[] args) {

        int arr[] = {2, 3, 4, 5, 6, 6,8,6,5,4};
        System.out.println(removeDuplicate(arr));

    }
}




