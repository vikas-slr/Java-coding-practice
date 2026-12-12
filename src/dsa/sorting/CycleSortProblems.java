package dsa.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CycleSortProblems {

    public static void main(String[] args) {
        int[] arr ={1,1,2,3,5,22,5,5,52,2,1,5,10,2,5,2,56,25,};
        System.out.println(Arrays.toString(arr));
        CycleSortProblems sc = new CycleSortProblems();
        List<Integer> a  = sc.findDisappearedNumbers(arr);
        System.out.println(a);
        System.out.println(Arrays.toString(arr));
        
    }

    public  int missingNumber(int[] nums) {
        int i = 0;
        while (i<nums.length) {

            int correct = nums[i];
            
            if( (correct<nums.length) && (nums[i] != nums[correct]) ){
                int temp = nums[correct];
                nums[correct] = nums[i];
                nums[i] = temp;
            }
            else i++;
            
        }
        
        int j = 0;
        while(j<nums.length){
            if(nums[j]!=j) break;
            j++;
        }
        return j;
    }

    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0;
        while (i<nums.length) {

            int correct = nums[i]-1;
            
            if( (correct<nums.length) && (nums[i] != nums[correct]) ){
                int temp = nums[correct];
                nums[correct] = nums[i];
                nums[i] = temp;
            }
            else i++;
            
        }
        List<Integer> list = new ArrayList<Integer>();
        int j = 1;
        while(j<=nums.length){
            if(nums[j-1]!=j) list.add(j);
            j++;
}
        return list;
    }

    





}