package basics.conditionals;
import java.util.*;

public class ElectricityBillCalculator {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.print("Enter units Counsumed : ");
      double a = sc.nextFloat();
      double bill = 0;

      if (a<=100 && a>=0){
        bill = a*1.50;
      }

      else if (a<=200 && a>=101){
        bill = (100*1.50) + ((a-100)*2.50);
      }

      else if (a<=300 && a>=201){
        bill = (100*1.50) + ((100)*2.50) + ((a-200)*4.00);
      }

      else if (  a>=301){
        bill = (100*1.50) + ((100)*2.50) + ((100)*4.00) + ((a-300)*6.00);
      }

    System.out.println("Total bill of you electrcity this months is " + bill); 
    sc.close();
    }


  }