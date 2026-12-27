package basics.arrays_arraylist;

// Given an array arr[] of positive integers. Return true if all the array elements are palindrome otherwise, return false.

public class Array_with_All_Palindromes {
    public static void main(String[] args) {
        int[] arr = {11,22,33,44,55};
        System.out.println(isPalinArray(arr));
        
    }

    public static boolean isPalinArray(int[] arr) {
        for (int num : arr) {
            if (!paildromeNumber(num)) {
                return false;
            }
        }
        return true;
    }

    static boolean paildromeNumber(int x){
        if(x<0 || ( x%10==0 && x!=0)) return false;
        int revNum = 0 , temp=x;
        while(temp!=0){
           int revDigit = temp%10;
           revNum = revNum*10 + revDigit;
           temp /= 10; 
        }
        
        return (revNum==x || x==0);
    }
}
