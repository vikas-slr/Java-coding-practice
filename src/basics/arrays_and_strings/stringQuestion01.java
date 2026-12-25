package basics.arrays_and_strings;

import java.util.Scanner;

public class stringQuestion01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String a = sc.nextLine();  // reads the input
        String b = sc.nextLine();
        int LenghtSum = a.length() + b.length(); // calculates the sum of length of both Strings
        boolean isLarger;

        if(a.compareTo(b)>0) isLarger = true;   
        else isLarger = false;

        String capA = capitalize(a);    // calls the capatilize function.
        String capB = capitalize(b);
        
        System.out.println(LenghtSum);                      // print statements...
        System.out.println((isLarger)?"Yes" : "No");
        System.out.println(capA+" "+ capB);

        sc.close();
    }

    static String capitalize(String s) {                     // this function  will capatlize first character (at index 0) of the string and return it . 
        if (s == null || s.isEmpty()) {                   // prevents NullPointerException
            return s;
        }
        return s.substring(0, 1).toUpperCase() + s.substring(1);    //used substring approch to capatilixe first chracter.
    }
}
