package basics.conditionals;
import java.util.Scanner;

public class OddEvenDetector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter a  Number : ");
        int a1 = sc.nextInt(); 

        if(a1%2 == 0){
            System.out.println("the number " + a1 + " is an even ");
        }

        else {
             System.out.println("the number " + a1 + " is an odd number");

        }
        
        sc.close();
    }



    
}