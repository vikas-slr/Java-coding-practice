package basics.fundamentals;

public class postIncrimentOperator {
    public static void main(String[] args) {
        int x = 5;
        x = x++;
        System.out.println(x); // will print 5 not 6 due to equal "=" operator.
    }
}
