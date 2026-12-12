package basics.patterns;

public class HollowSquarePattern {
    // public static void main(String[] args) {
    //     int sum = sum(new int[]  {1,2,3,5,5,5,5,5,5,55});
    //     System.out.println(sum);
    // }


    // static int sum(int ...a){
    //     int total = 0;
    //     for(int i = 0 ; i<a.length ; i++)  total+= a[i];
    //     return total;

    // }


    public static void main(String[] args) {
        int n = 5;
         for(int i = 1;i<=n; i++){
            for(int j = 1 ; j<=n;j++){
                if(j==1 || j == n || i==1 || i==n) System.out.print("@ ");
                // else if(j==i) System.out.print("@ ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
