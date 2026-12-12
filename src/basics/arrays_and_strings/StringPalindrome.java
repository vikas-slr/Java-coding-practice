package basics.arrays_and_strings;

public class StringPalindrome {
    public static void main(String[] args) {
        String s = "madam";
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        String t = sb.toString();

        System.out.println(s.equals(t));

    }




    


    
}
