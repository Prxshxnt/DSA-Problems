package LoopProblems;

import java.util.Scanner;

public class PrintCountingNtoOne {
        public static void main(String[] args) {
            System.out.print("Enter the value of n: ");
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();

            for (int i = n; i >=1 ; i--) {
                System.out.println( "i = "+i);
            }
        }
}
