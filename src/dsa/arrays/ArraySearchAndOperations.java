package dsa.arrays;



public class ArraySearchAndOperations {
    public static void main(String[] args) {
        int arrr[] = {5,8,9,8,2,6};
        subArray(arrr);
    }

    public static int BinarySearchIndexAccending(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1; 

        while (start <= end) {
            int middle = (start) + (end - start) / 2;

            if (nums[middle] > target) {
                end = middle - 1;
            }

            else if (nums[middle] < target) {
                start = middle + 1;
            } else
                return middle;
        }
        return -1;
    }

    public static int BinarySearchIndexDesending(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int middle = (start) + (end - start) / 2;

            if (nums[middle] < target) {
                end = middle - 1;
            }

            else if (nums[middle] > target) {
                start = middle + 1;
            } else
                return middle;
        }
        return -1;
    }

    public static int SearchInsertPositionAssending(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int middle = (start) + (end - start) / 2;

        while (start <= end) {
            if (nums[middle] > target) {
                end = middle - 1;
                middle = (start) + (end - start) / 2;
            }

            else if (nums[middle] < target) {
                start = middle + 1;
                middle = (start) + (end - start) / 2;
            } else
                return middle;
        }
        // if (end < 0 || start < 0)
        // return middle;
        // else
        // return middle + 1;

        return start;
    }

    public static int[] reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        return arr;
    }

    public static int orderAgnosticBinarySearch(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        boolean isAccendind = nums[start] < nums[end];
        if (isAccendind)
            return BinarySearchIndexAccending(nums, target);
        else
            return BinarySearchIndexDesending(nums, target);
    }

    public static int FloorNumberArray(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        boolean isAccendind = nums[start] < nums[end];

        if (isAccendind) {
            while (start <= end) {
                int middle = (start) + (end - start) / 2;

                if (nums[middle] > target) {
                    end = middle - 1;
                }

                else if (nums[middle] < target) {
                    start = middle + 1;
                } else
                    return middle;
            }
            return end;
        }

        else {
            while (start <= end) {
                int middle = (start) + (end - start) / 2;

                if (nums[middle] > target) {
                    end = middle - 1;
                }

                else if (nums[middle] < target) {
                    start = middle + 1;
                } else
                    return middle;
            }
            return end;

        }

    }

    public static char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            int middle = (start) + (end - start) / 2;
            if (letters[middle] > target)  end = middle - 1;
            else   start = middle + 1;   
        }

        return letters[start%letters.length];
    }

    public static  int[] searchRange(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        int s = start ;
        while (start<=end) {
            int middle = start + (end-start)/2;
            if(nums[middle] > target) end = middle-1;
            else if(nums[middle] < target) start = middle+1;
            else s = middle; 
    }

    return new int[] {s};

    }

    // important have to learn one moreee
    public static int reachNumber(int target) {
        target = Math.abs(target);
          int sum = 0;
          int step = 0;
          while (sum<target) {
            step++;
            sum+=step;
          }

          while ((target-sum)%2!=0) {
            step++;
            sum+=step;
          }
          return step;
    } 

    public static  void subArray(int[] arr){
        int vk = arr.length;
    
        for (int i = 0; i < vk; i++) {
            
            for (int j = i; j < vk; j++) {
                
                System.out.print(" ( ");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.print(") ,");
            }
                System.out.println();
        }
                System.out.println("Program Succesfully Finished!");
    }

    
    














}
