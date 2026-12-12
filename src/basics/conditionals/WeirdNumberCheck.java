package basics.conditionals;
import java.util.Scanner;

public class WeirdNumberCheck {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        
        int n = input.nextInt();
        
        if(n % 2 != 0){
            System.out.println("Weird");
        }
        
        else if(n%2==0 && n >= 2 && n <= 5){
            System.out.println("Not Weird");
        }
        
        else if(n%5==0 && n >= 5 && n <= 20){
            System.out.println("Weird");
        }
        
        else if(n%2==0 && n>20 ){
            System.out.println("Not Weird");
        }
        
        input.close();
    }
}
