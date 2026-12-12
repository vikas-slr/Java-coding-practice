package dsa.arrays;

import java.util.Arrays;

public class ArrayPracticePlayground {
    public static void main(String[] args) {
        // int[] arr2 = { 1, 2, 3, 4, 6, 7, 8, 9, 10,
        //         11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
        //         21, 22, 23, 24, 25, 26, 27, 28, 29, 30,
        //         31, 32, 33, 34, 35, 36, 37, 38, 39, 40,
        //         41, 42, 43, 44, 45, 46, 47, 48, 49, 50 };
        // int arr4[] = {2,3,4,5,5,5,5,5,6,7,8,9,10};   
        int arrr[] = {5,8,9,4,3,2};
        Object[] a = {1,2};
        // char[] arr3 = {'c','f','j'};
        
        
        // System.out.println("target: " + Arrays.toString(ArraySearchAndOperations.searchRange(arr2, 1)));      
        // System.out.println("target: " + ArraySearchAndOperations.nextGreatestLetter(arr3,'f'));      
        // System.out.println("Index of target is " + ArraySearchAndOperations.BinarySearchIndexAccending(arr2,24));
        // System.out.println("Index of target is " + orderAgnosticBinarySearch(arr2,
        // 24));
        // System.out.println("Index of target is " + SearchInsertPositionAssending(arr2, 5));
        // reverseArray(arr2);
        // System.out.println(Arrays.toString(arr2));
        // System.out.println("Index of target is " + BinarySearchIndexDesending(arr2,
        // 24));
        // System.out.println("Index of target is " + orderAgnosticBinarySearch(arr2,
        // 24));
        // System.out.println("Index of target is " + FloorNumberArray(arr2, 5));
        // System.out.println("Count " + ArraySearchAndOperations.reachNumber(1));
        // ArraySearchAndOperations.subArray(arrr);
        Arrays.sort(arrr);
        System.out.println(Arrays.toString(arrr));
        System.out.println(a);
        System.out.println(a.getClass().getSimpleName());    
    
    }
}
