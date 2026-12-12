package basics.fundamentals;
import  java.util.Scanner;
public class StudentDetailsInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Your Section : ");
        char sec = sc.next().charAt(0);
        System.out.print("Enter Your Roll NO : ");
        int roll = sc.nextInt();
        System.out.println();

        System.out.println("My Name is " + name +"."); 
        System.out.println("I am in " + sec +" Section."); 
        System.out.println("My Roll no is " + roll +"."); 
        sc.close();
    }
}
