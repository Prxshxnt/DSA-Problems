package LoopProblems;

import java.util.Scanner;

public class PrintNo {
    public static void main(String[] args) {
        System.out.print("Enter the value of n: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <=n ; i++) {
            if (i==15){
                break;
            }
            System.out.println( "i = "+i);

        }
    }
}
