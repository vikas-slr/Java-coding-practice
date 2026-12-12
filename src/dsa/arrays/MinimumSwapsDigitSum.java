package dsa.arrays;

/*3551. Minimum Swaps to Sort by Digit Sum
Medium
Topics
premium lock icon
Companies
Hint
You are given an array nums of distinct positive integers. You need to sort the array in increasing order based on the sum of the digits of each number. If two numbers have the same digit sum, the smaller number appears first in the sorted order.

Return the minimum number of swaps required to rearrange nums into this sorted order.

A swap is defined as exchanging the values at two distinct positions in the array.


Example 1:

Input: nums = [37,100]

Output: 1

Explanation:

Compute the digit sum for each integer: [3 + 7 = 10, 1 + 0 + 0 = 1] → [10, 1]
Sort the integers based on digit sum: [100, 37]. Swap 37 with 100 to obtain the sorted order.
Thus, the minimum number of swaps required to rearrange nums is 1.
*/
public class MinimumSwapsDigitSum {
   public static void main(String[] args) {
    int[] vikas = {55, 65};
    int[]  vk = diigtSum(vikas);
    for(int i = 0 ; i<vk.length; i++)
        System.out.print(vk[i]+" ");
   }




   public static int[] diigtSum(int[] vikas ){
            int[] vk1 = new int[vikas.length];
            
            for(int i = 0 ; i<=vikas.length-1 ; i++){
                int revDigitSum = 0;
            for(int temp = vikas[i] ; temp!=0 ; temp/=10){
                    
                    int digit = temp%10;
                    revDigitSum = revDigitSum+digit;
                
            }
                vk1[i] = revDigitSum;
        }
            return vk1;
   }

   /**
    * Innerarray_digit_sum
    */
   public class Innerarray_digit_sum {
   
    
   }

}

