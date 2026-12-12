package basics.math_and_loops;

 
public class PrimeNumberCounter {
        public static void main(String[] args) {
            int prime = primeNum(10);
        System.out.println(prime);
}

        public static int primeNum(int x){
            int total_prime_numbers = 0;
            for(int i=1 ; i<x ; i++ ){
                int num_prime_Factors = 0;
                for(int j = 1; j<=i ; j++){
                    if(i%j==0) num_prime_Factors++ ;
                }
                if(num_prime_Factors == 2) total_prime_numbers++;
            }

            return total_prime_numbers;
        }
    }
    