package dsa.maths;

public class ThreeDivisors {
    public static void main(String[] args) {
        boolean vikas = threeDivisors(1);
        System.out.println(vikas);
    }
    
    public static boolean threeDivisors(int n){
        int count = 0 ;
        for (int i = 1; i <= n; i++) if(n%i == 0) count++;
        if(count==3)return true;
        else return false;
    }
}
