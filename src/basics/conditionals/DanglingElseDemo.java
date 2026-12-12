package basics.conditionals;

public class DanglingElseDemo {
    public static void main(String[] args) {
        int x = 10;
        if(x>5)
            if(x>20) System.out.println("A");

        else System.out.println("B");
    }
}