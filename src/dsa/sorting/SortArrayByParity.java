package dsa.sorting;

import java.util.Arrays;

public class SortArrayByParity {


    public static void main(String[] args) {
        int[] arr = {1,3,0,5,566,5,44,3,53,4,222,2,4};
        System.out.println(Arrays.toString(arr));
        // sortArrayByParity(arr);
        sortArrayByParityTP(arr);
        System.out.println(Arrays.toString(arr));
        
    }


    public static int[] sortArrayByParity(int[] nums) {
        for(int i =0 ; i<nums.length; i++){
            boolean isSwap =false;
            for(int j = 1; j<nums.length;j++){
                if(!isEven(nums[j-1])&& isEven(nums[j])){
                    int temp = nums[j];
                    nums[j] = nums[j-1];
                    nums[j-1] = temp;
                    isSwap= true;
                }
                
            }
            if(!isSwap) break;
        }
        return nums;
    }

    public static boolean isEven(int n){
        if(n%2==0) return true;
        else return false;
    }

    public static int[] sortArrayByParityTP(int[] nums){
//have to solve using two pointer
        for(int i = 1; i<nums.length;){
            if(!isEven(nums[i-1])&& isEven(nums[i])){
                    int temp = nums[i];
                    nums[i] = nums[i-1];
                    nums[i-1] = temp;
                    
                }
            else i++;
        }


        return nums;
    }
}
