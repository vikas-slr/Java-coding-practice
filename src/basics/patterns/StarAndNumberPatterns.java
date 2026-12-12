package basics.patterns;

public class StarAndNumberPatterns {

    public static void main(String[] args) {
        pattern3(5);
    }

    /*
     * *****
     * *****
     * *****
     * *****
     * *****
     */
    static void pattern1(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *
     * **
     * ***
     * ****
     * *****
     */
    static void pattern2(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *****
     * ****
     * ***
     * **
     * *
     */
    static void pattern3(int n) {
        for (int row = 1; row < 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /*
     * 1
     * 1 2
     * 1 2 3
     * 1 2 3 4
     * 1 2 3 4 5
     */
    static void pattern4(int n) {
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }

    /*
     * *
     * **
     * ***
     * ****
     * *****
     * ****
     * ***
     * **
     * *
     */
    static void pattern5(int n) {
        for (int row = 1; row <= 2 * n - 1; row++) {
            int totalStars = row <= n ? row : 2 * n - row;
            for (int col = 1; col <= totalStars; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *
     * **
     * ***
     * ****
     * *****
     */
    static void pattern6(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= n - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *****
     * ****
     * ***
     * **
     * *
     */
    static void pattern7(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= row - 1; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= n - row + 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *
     * ***
     * *****
     * *******
     * *********
     */
    static void pattern8(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= n - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 2 * row - 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *********
     * *******
     * *****
     * ***
     * *
     */
    static void pattern9(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= row - 1; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= 2 * (n - row) + 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     * *
     * * *
     * * * *
     * * * * *
     * * * * * *
     */
    static void pattern10(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= n - row; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= row; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /*
     * * * * * *
     * * * * *
     * * * *
     * * *
     * *
     */
    static void pattern11(int n) {
        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= row - 1; space++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= n - row + 1; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    /*
     * * * * * *
     * * * * *
     * * * *
     * * *
     * *
     * *
     * * *
     * * * *
     * * * * *
     * * * * * *
     */
    static void pattern12(int n) {
        pattern11(n); // top half (inverted triangle)
        pattern10(n); // bottom half (normal triangle)
    }
}