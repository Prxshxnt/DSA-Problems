package PracticeSet2;

import java.math.BigDecimal;
import java.util.Scanner;

public class electricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Total units. ");
        
        double unit = sc.nextDouble();
        
        double amount = 0;

        if (unit < 100){
            amount = 10;
            amount = unit * amount;
            System.out.println(amount);
        } else if (unit < 200) {
            amount = 15;
            amount = unit * amount;
            System.out.println(amount);
        } else if (unit < 300) {
            amount = 20;
            amount = unit * amount;
            System.out.println(amount);
        }else if (unit > 300){
            amount = 25;
            amount = unit * amount;
            System.out.println(amount);
    }else {

        }
    }
}
