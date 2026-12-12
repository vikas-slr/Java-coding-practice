package basics.arrays_and_strings;
import java.util.Scanner;
public class ArraySum {
    public static void main(String[] args) {
       sumArray();
    }

    public static void sumArray(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of the arary you wnat to create: ");
        int n = sc.nextInt();
        int[] arr = new  int[n];
         for(int i=0;i<arr.length;i++){
            System.out.print("Enter value at index "+i+" : ");
            int a = sc.nextInt();
            arr[i] = a;
         }

        int sum =0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
         }
        System.out.println("Sum of all value of the arary is "+sum);

        sc.close(); 
    }
}
