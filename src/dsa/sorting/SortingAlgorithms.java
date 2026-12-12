package dsa.sorting;



public class SortingAlgorithms {


    public static void bubbleSortAssending(int[] arr){
        
       for(int i = 0; i<arr.length; i++){
             boolean a = false;
             for(int j = 1; j<arr.length - i ;j++){
                  if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    a= true;
                  }
                }
                if(a==false) break;
       }
      
    }

    public static void bubbleSortDecending(int[] arr){
        
       for(int i = 0; i<arr.length; i++){
             boolean a = false;
             for(int j = 1; j<arr.length - i ;j++){
                  if(arr[j]>arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    a= true;
                  }
                }
            if(a==false) break;
       }
      
    }

    public static void selectionSortAssending(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int max = arr[0];
            int maxIndex = 0;
            for (int j = 1; j < arr.length - i; j++) {
                if(arr[j]>max) {
                    max = arr[j];
                    maxIndex = j;
                }
            }
            int temp = arr[arr.length-i-1];
            arr[arr.length-i-1] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }

    public static void selectionSortDecending(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int min = arr[0];
            int minIndex = 0;
            for (int j = 1; j < arr.length - i; j++) {
                if(arr[j]<min) {
                    min = arr[j];
                    minIndex = j;
                }
            }
            int temp = arr[arr.length-i-1];
            arr[arr.length-i-1] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void insertionSortAssending(int[] arr){
        
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j > 0; j--) {
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
                else break;
            }
        }
    }

    public static void insertionSortDecending(int[] arr){
        
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j > 0; j--) {
                if(arr[j]>arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
                else break;
            }
        }
    }

    public static void cycleSort(int[] arr){
        int i = 0;
        while (i<arr.length-1) {
            int correct = arr[i]-1;
            if(arr[i] != arr[correct]){
                int temp = arr[correct];
                arr[correct] = arr[i];
                arr[i] = temp;
            }
            else i++;
            
        }
    }













}
