package basics.conditionals;
import java.util.Scanner;
public class VotingEligibility {

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your Age :");   
        int age = sc.nextInt(); 
        if (age>=18) {
            System.out.println("Your are eligble for vote");
                      }
        else {
                System.out.println("You are not Eligble for vote");
            }
            sc.close();
        
        }




        



        

}
