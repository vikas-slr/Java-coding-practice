package basics.math_and_loops;
import java.util.Scanner;

public class FibonacciSeries {

       public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first Number of the fibonacci series : ");
        int num1 = input.nextInt();
        System.out.print("Enter the Second Number of the fibonacci series : ");
        int num2 = input.nextInt();
        
        System.out.print("Enter value of n for which you have to find the Value : ");
        int n1 = input.nextInt();
        System.out.println();

        int finalTerm = 0;
        int i = 1;


        while (i<= n1) {
            System.out.print(num1+" ");
            int temp = num2;
            num2 += num1;
            if(i==n1) finalTerm = num1;   
            num1 = temp;
            i++;
        
            
        }
        System.out.println();
        System.out.println("The nth value of the series is : " + finalTerm);
        input.close();
       }

}
