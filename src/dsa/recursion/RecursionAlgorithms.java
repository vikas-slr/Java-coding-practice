package dsa.recursion;

public class RecursionAlgorithms {
    public static void main(String[] args) {
        // int[] arr = { 1, 3, 4, 5, 6, 7, 8, 10 };
        // System.out.println(binarySearchRecursion(arr, 10, 0, arr.length - 1));
        System.out.println(fibbonaccci(0, 1, 7));
    }

    public static int binarySearchRecursion(int[] nums, int target, int start, int end) {

        if (start <= end) {

            int middle = start + (end - start) / 2;
            if (nums[middle] > target)
                return binarySearchRecursion(nums, target, start, middle - 1);
            else if (nums[middle] < target)
                return binarySearchRecursion(nums, target, middle + 1, end);
            else
                return middle;
        } else
            return -1;

    }


    public static int fibbonaccci(int first, int second,int n){
        if(n==first) return first;
        else if (n==second) return  second;
        else return fibbonaccci(first, second, n-1) + fibbonaccci(first, second, n-2);
    }

}
