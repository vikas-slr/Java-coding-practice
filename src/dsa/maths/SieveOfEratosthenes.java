package dsa.maths;

public class SieveOfEratosthenes {
          public static void main(String[] args) {
            int prime = primeNum(555);
            System.out.println(prime);
}




    /*     public static int primeNum(int n){
            int total_prime_numbers = 0;
            int[] primeArray = new int[n];
            for(int i=2 ; i<n ; i++) primeArray[i] = 1;
            for(int k = 2 ; k<n ; k++){
                if(primeArray[k] == 1){
                    for(int j = 2*k ; j<n ; j+=k) primeArray[j] = 0;
                }
            }
            for(int g = 2 ; g<n ; g++) {
                if(primeArray[g] == 1) total_prime_numbers++;
            }
            return total_prime_numbers;
        }
*/

// optimised to minimum time complaxity by chnging line 33 & 35 
        public static int primeNum(int n){
            int total_prime_numbers = 0;
            int[] primeArray = new int[n];
            for(int i=2 ; i<n ; i++) primeArray[i] = 1;
            for(int k = 2 ; k<(Math.sqrt(n)) ; k++){       // changes the condition to root of n ans after that it become more 
                if(primeArray[k] == 1){
                    for(int j = k*k ; j<n ; j+=k) primeArray[j] = 0;
                }

            }
            for(int g = 2 ; g<n ; g++) {
               if(primeArray[g] == 1) total_prime_numbers++;
            }
            return total_prime_numbers;
        }

}
