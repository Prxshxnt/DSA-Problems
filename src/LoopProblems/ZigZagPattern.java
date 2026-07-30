package LoopProblems;

public class ZigZagPattern {
    public static void main(String[] args) {
        int n = 5;

        // Upper half
        for (int row = 0; row < n; row++) {

            // Leading spaces
            for (int space = 0; space < row; space++) {
                System.out.print(" ");
            }

            // First star
            System.out.print("*");

            // Spaces between stars
            if (row != n - 1) {
                for (int space = 0; space < 2 * (n - row - 1) - 1; space++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half
        for (int row = n - 2; row >= 0; row--) {

            // Leading spaces
            for (int space = 0; space < row; space++) {
                System.out.print(" ");
            }

            // First star
            System.out.print("*");

            // Spaces between stars
            for (int space = 0; space < 2 * (n - row - 1) - 1; space++) {
                System.out.print(" ");
            }

            System.out.print("*");

            System.out.println();
        }
    }
}