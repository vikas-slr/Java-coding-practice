package basics.math_and_loops;


// (a + 2 ^ 0 * b), (a + 2 ^ 0 * b + 2 ^ 1 * b) ,...,(a+2^ 0 * b+2^ 1 * b+...+2^ n-1 * b)


// We use the integers a, b, and n to create the following series:
// (a+2b), (a+2º 6+2¹ b),..., (a+20+2b+...+2n-1.6)
// You are given q queries in the form of a, b, and n. For each query, print the series corresponding to the given a, b, and n values as a single line of n space-separated integers.
// Input Format
// The first line contains an integer, q, denoting the number of queries.
// Each line i of the q subsequent lines contains three space-separated integers describing the respective a, b, and nį values for that query.
// Constraints
// 0 <= q <= 500
// 0 <= a, b <= 50
// 1 <= n <= 15
// Output Format
// For each query, print the corresponding series on a new line. Each series must be printed in order as a single line of n space-separated integers.




import java.util.Scanner;

public class PowerSeriesGenerator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int q = input.nextInt();
        for(int i=0 ; i<q ; i++){
            int a = input.nextInt();
            int b = input.nextInt();
            int n = input.nextInt();
            
            int first_term = a;
                for(int j = 0 ; j<n ; j++ ){
                    first_term += (1 << j)*b;
                    System.out.print(first_term + " ");
                }
            System.out.println();
        }
    input.close();
    }
}
