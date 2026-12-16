package arrays;
//check wheather the array sorted or not
public class SortedArray {

    //    iterate the entire array and from the index 1 (arr[i]) with its previous index(arr(i-1))
//    if it is less then is sorted then returns true or else return false
    static boolean isSorted(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] >= arr[i - 1]) {

            } else {

                return false;
            }
        }
        return true;
    }
        public static void main (String[]args){
             int arr[] = {3, 6, 2, 6, 8, 3, 2};
            //int arr[] = {1, 2, 3, 4, 5, 6, 8};
            boolean sorted = isSorted(arr);
            System.out.println(sorted);

        }
    }


