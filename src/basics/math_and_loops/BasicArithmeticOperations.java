package basics.math_and_loops;

import java.util.Scanner;


public class BasicArithmeticOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first Number : ");
        int a1 = sc.nextInt();
        System.out.print("Enter the Second Number : ");
        int a2 = sc.nextInt();
        
        
        
        int mlty = a1 * a2;
        int sum = a1 + a2  ;
        int subt = a1-a2;
        int remainder = a1%a2;
        int div = a1/a2;

        
        System.out.println("the multiplication of " + a1 + " X " +  a2 +  " is " + mlty);
        System.out.println("the adittion of " + a1 + " + " +  a2 +  " is " + sum);
        System.out.println("the diffrence when " + a2 + " is substracted from " +  a1 +  " is " + subt);
        System.out.println("the remainder of  " + a1 + " when divided by " +  a2 +  " is " + remainder);
        System.out.println( a1 + " divided by " +  a2 +  " is " + div);
        sc.close();
    }
}