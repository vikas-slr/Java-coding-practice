package basics.arrays_and_strings;

public class DefangingIPAddress {
    public static void main(String[] args) {
        String vk ="1.1.1.1";
        StringBuilder sc = new StringBuilder(vk);
        for(int i = 0;i<sc.length();i++){
            if(sc.charAt(i)=='.'){
                sc.replace(i, i+1, "[.]");
                i+=2;
            }
        }
        System.out.println(sc);
    }
}
