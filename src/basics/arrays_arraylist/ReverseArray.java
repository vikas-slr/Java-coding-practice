package basics.arrays_arraylist;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44,55,66,77,88,99};
        reverseArray(arr); 
        System.out.println(Arrays.toString(arr));
    }
 // used two pointer approch
    public static  void reverseArray(int arr[]) {
        int start = 0;                //strat index
        int end = arr.length-1;       //second poiter at last index.
        
        while(start<end){             //loop will run till start pointer is less than end pointer as after that for one time they will we at same position and after that they are going to repeat in reverse order..
            int temp = arr[start];    //swapping using a third variable temp.
            arr[start] = arr[end];
            arr[end]= temp;
            start++;
            end--;
        }
    }
}
