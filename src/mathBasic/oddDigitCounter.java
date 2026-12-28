package mathBasic;

import Loop.loops;

class solution{
    public int counter(int n){
        long num = Math.abs((long)n);
        if (num==0) {
                    return 0;

        }
        int count = 0;

        while (num>0) {
                        int digit = (int) (num % 10);
 

            if (digit % 2 != 0) {
                count++;}
            num /=10;
      }
      return count;
    }
}

public class oddDigitCounter {
    public static void main(String[] args) {
        int n =2224537;
        solution s = new solution();

        System.out.println(s.counter(n));
    }

    
}