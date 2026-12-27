package dsa.maths;

public class PalindromeNumber {
    public static void main(String[] args) {
        boolean vikas = paildromeNumber(123);
        System.out.println(vikas);
    }



    public static boolean paildromeNumber(int x){
        if(x<0 || ( x%10==0 && x!=0)) return false;
        int revNum = 0 , temp=x;
        while(temp!=0){
           int revDigit = temp%10;
           revNum = revNum*10 + revDigit;
           temp /= 10; 
        }
        
        return (revNum==x || x==0);
    }

}


