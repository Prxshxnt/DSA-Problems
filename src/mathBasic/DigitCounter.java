package mathBasic;

import Loop.loops;

class solution{
    public int counter(int n){
        long num = Math.abs((long)n);
        if (num==0) {
                    return 1;

        }
        int count = 0;

        while (num>0) {
            num /=10;
            count++;
      }
      return count;
    }
}

public class DigitCounter {
    public static void main(String[] args) {
        int n =942;
        solution s = new solution();

        System.out.println(s.counter(n));
    }

    
}