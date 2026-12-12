package basics.patterns;





public class BasicPatterns {
    public static void main(String[] args) {
        // squarePattern();
        // rightTriangularPattern();
        // downRightTriangularPattern();
        numberRightTringle();
    }

    // * * * * *
    // * * * * *
    // * * * * *
    // * * * * *
    // * * * * *

    public static void squarePattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {            
                System.out.print("* ");
            }

            System.out.println();
        }
    }
    // *
    // * *
    // * * *
    // * * * *
    // * * * * *
    public static void rightTriangularPattern(){
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {            
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    // * * * * *
    // * * * *
    // * * *
    // * *
    // *

    public static void downRightTriangularPattern(){
        for (int i = 1; i <= 5; i++) {
            for (int j = i; j <= 5; j++) {            
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    // 1
    // 1 2
    // 1 2 3
    // 1 2 3 4
    // 1 2 3 4 5

    public static void numberRightTringle(){
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {            
                System.out.print(j+" ");
            }

            System.out.println();
        }
    }

    // *
    // * *
    // * * *
    // * * * *
    // * * * * *
    // * * * *
    // * * *
    // * *
    // *
    public static void pyramid(){
       for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {            
                System.out.print("* ");
            }

            System.out.println();
        }
    }









    
}