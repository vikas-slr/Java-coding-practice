package basics.fundamentals;

import java.util.Scanner;

public class CharStringIntInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Name");
        String a1 = sc.next();
        System.out.println("Enter your section");
        char a2 = sc.next().charAt(0);
        System.out.println("Enter Roll Number");
        int a3 = sc.nextInt(); 
        
        
        
        System.out.println("My Name is " + a1 + " I am in " + a2 + " Section" + " My Roll number is " + a3 );
        // System.out.println();
        // System.out.println();
       
        sc.close();
    }
}