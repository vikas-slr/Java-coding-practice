package basics.math_and_loops;

public class FactorialRecursion {
    // public static void main(String[] args) {
    //     long a = factorial_recur(5);
    //     System.out.println(a);
    // }

    public  long factorial_recur(int x) {
        if (x == 0)
            return 1;
        else
            return x * factorial_recur(x - 1);
    }
}
