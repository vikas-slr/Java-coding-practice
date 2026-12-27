package basics.arrays_and_strings;

import java.util.Scanner;

// substring of a range without using any function.

public class substringWithoutLibFunction {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String S = in.next();
        int start = in.nextInt();
        int end = in.nextInt();
        String a = "";           //initilized an empty string.
        for(int i = start; i < end;i++){
            a += S.charAt(i);    //concanate each character at index i to string a.
        }
        System.out.println(a);
        in.close();
    }
}                 