package basics.arrays_arraylist;

import java.util.ArrayList;

public class arraylist_basic {


    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        System.out.println(getAlternates(arr));
    }


    public static ArrayList<Integer> getAlternates(int arr[]) {
        ArrayList<Integer> arrayList = new ArrayList<>(arr.length/2);
        for(int i = 0; i<arr.length; i+=2){
           arrayList.add(arr[i]);
        }
    return arrayList;
}

}
