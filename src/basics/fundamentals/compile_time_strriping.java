package basics.fundamentals;

public class compile_time_strriping {
    public static void main(String[] args) {
        int salary = 10_00_000;             // java automaticcally strips uderscores in numeric literals introduced in java 7...
        System.out.println(salary);         // will print the value without underscores
    }
}
