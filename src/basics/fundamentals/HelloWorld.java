package basics.fundamentals;
import basics.math_and_loops.FactorialRecursion;

public class HelloWorld {
	public static void main(String[] args) {
		FactorialRecursion ab = new FactorialRecursion();
		System.out.println("Hello World, I am Vikas");
		long a = ab.factorial_recur(5);
		System.out.println(a);
	}

}