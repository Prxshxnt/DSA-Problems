class pattern {
    int n = 5;
    char m= 'E';

    public void pattern1(){
                for (int i = 1; i<=4; i++) {
            for (int j = 1; j <=4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
    public void pattern2(){
                for (int i = 1; i<=4; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
    public void pattern3(){
                for (int i = 1; i<=5; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j +" ");
            }
            System.out.println();
        }

    }
        public void pattern4(){
                for (int i = 1; i<=5; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(i +" ");
            }
            System.out.println();
        }

    }
        public void pattern5(){
                for (int i = 1; i<=n; i++) {
            for (int j = 1; j <=n-i+1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }

            public void pattern6(){
                for (int i = 1; i<=n; i++) {
            for (int j = 1; j <=n-i+1; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
            public void pattern7(){
                for (int i = 1; i<=n; i++) {
            for (int j = 1; j <=n-i+1; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <=2*i-1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
            public void pattern8(){
                for (int i = 0; i<n; i++) {
            for (int j = 0; j <i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k <2*n-(2*i+1); k++) {
                System.out.print("*");
            }
            for (int index = 0; index < i; index++) {
                System.out.print(" ");
            }
            System.out.println();
        }

    }
            public void pattern9(){
                for (int i = 1; i<=n; i++) {
            for (int j = 1; j <=n-i+1; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <=2*i-1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i<=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <=(2*n+1)-(2*i); k++) {
                System.out.print("*");
            }
            for (int index = 1; index <= i; index++) {
                System.out.print(" ");
            }
            System.out.println();
        }

    }
    
    public void pattern10() {

        // Upper Half (Increasing Stars)
        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower Half (Decreasing Stars)
        for (int i = n - 2; i >= 0; i--) {

            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public void pattern11(){
        int start =1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0 ) start=1; else start=0;{
                for (int j = 0; j <= i; j++) {
                    System.out.print(start+" ");
                    start = 1- start;
                }
            }
            System.out.println();
        }
    }

public void pattern12() {

    for (int i = 1; i <= n; i++) {

        // Increasing numbers
        for (int j = 1; j <= i; j++) {
            System.out.print(j);
        }

        // Spaces
        for (int j = 1; j <= 2 * (n - i); j++) {
            System.out.print(" ");
        }

        // Decreasing numbers
        for (int k = i; k >= 1; k--) {
            System.out.print(k);
        }

        System.out.println();
    }
}

public void pattern13() {

    int count = 1;

    for (int i = 1; i <= n; i++) {

        for (int j = 1; j <= i; j++) {

            System.out.print(count + " ");
            count++;
        }

        System.out.println();
    }
}
public void pattern14() {


    for (char i = 'A'; i <= m; i++) {

        for (char j = 'A'; j <= i; j++) {

            System.out.print(j + " ");
        }

        System.out.println();
    }
}
public void pattern15() {

    for (char i = 'A'; i <= m; i++) {

        for (char j = 'A'; j <= m-i+'A'; j++) {

            System.out.print(j+ " ");
        }

        System.out.println();
    }
}

    public void pattern16(){
        

    for (char i = 'A'; i <= m; i++) {

        int breakpoint = (2 * (i - 'A') + 1) / 2;

        // Spaces
        for (int j = 1; j <= m - i; j++) {
            System.out.print("  ");
        }

        // Increasing and Decreasing Alphabets
        for (int j = 0; j < 2 * (i - 'A') + 1; j++) {

            char ch;

            if (j <= breakpoint) {
                ch = (char) ('A' + j);
            } else {
                ch = (char) ('A' + (2 * (i - 'A') - j));
            }

            System.out.print(ch + " ");
        }

        System.out.println();
    }
}

    public void pattern17(){
        for (char i = 'E'; i >= 'A'; i--) {
            for (char j = i ; j <= 'E'; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    void pattern18(){
        for (int i = 0; i < n; i++) {
            for (int j = n; j > i; j--) {
                System.out.print("*");
            }
            for (int j = 0; j < 2 * i; j++) {
                System.out.print(" ");
            }
            for (int j = n; j > i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }

         for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < 2*(n-i)-2; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i+1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    void pattern19(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");  
            }

            for (int j = 0; j < 2*(n-i) ; j++) {
                System.out.print(" ");  
            }            

            for (int j = 0; j < i; j++) {
                System.out.print("*");  
            }            
            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");  
            }

            for (int j = 0; j < 2*i ; j++) {
                System.out.print(" ");  
            }            

            for (int j = 0; j < n-i; j++) {
                System.out.print("*");  
            }            
            System.out.println();
        }

    }

    void pattern20(){
        for (int i = 0; i <4; i++) {
            for (int j = 0; j <4 ; j++) {
                if (i==0|| j==0 || i==4-1 || j==4-1) {
                    System.out.print(" *");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

     public void pattern21() {
        int n = 4;

        for (int i = 0; i < 2 * n - 1; i++) {
            for (int j = 0; j < 2 * n - 1; j++) {

                int top = i;
                int left = j;
                int right = (2 * n - 2) - j;
                int bottom = (2 * n - 2) - i;

                System.out.print(
                    n - Math.min(Math.min(top, bottom),
                                 Math.min(left, right))
                );
            }
            System.out.println();
        }
    }
 public static void main(String[] args) {

    pattern pa = new pattern();

    System.out.println("========== PATTERN 1 ==========");
    pa.pattern1();
    System.out.println();

    System.out.println("========== PATTERN 2 ==========");
    pa.pattern2();
    System.out.println();

    System.out.println("========== PATTERN 3 ==========");
    pa.pattern3();
    System.out.println();

    System.out.println("========== PATTERN 4 ==========");
    pa.pattern4();
    System.out.println();

    System.out.println("========== PATTERN 5 ==========");
    pa.pattern5();
    System.out.println();

    System.out.println("========== PATTERN 6 ==========");
    pa.pattern6();
    System.out.println();

    System.out.println("========== PATTERN 7 ==========");
    pa.pattern7();
    System.out.println();

    System.out.println("========== PATTERN 8 ==========");
    pa.pattern8();
    System.out.println();

    System.out.println("========== PATTERN 9 ==========");
    pa.pattern9();
    System.out.println();

    System.out.println("========== PATTERN 10 ==========");
    pa.pattern10();
    System.out.println();

    System.out.println("========== PATTERN 11 ==========");
    pa.pattern11();
    System.out.println();

    System.out.println("========== PATTERN 12 ==========");
    pa.pattern12();
    System.out.println();

    System.out.println("========== PATTERN 13 ==========");
    pa.pattern13();
    System.out.println();

    System.out.println("========== PATTERN 14 ==========");
    pa.pattern14();
    System.out.println();

    System.out.println("========== PATTERN 15 ==========");
    pa.pattern15();
    System.out.println();

    System.out.println("========== PATTERN 16 ==========");
    pa.pattern16();
    System.out.println();

    System.out.println("========== PATTERN 17 ==========");
    pa.pattern17();
    System.out.println();    
    
    System.out.println("========== PATTERN 18 ==========");
    pa.pattern18();
    System.out.println();  

    System.out.println("========== PATTERN 19 ==========");
    pa.pattern19();
    System.out.println();    

    System.out.println("========== PATTERN 20 ==========");
    pa.pattern20();
    System.out.println();    


    System.out.println("========== PATTERN 21 ==========");
    pa.pattern21();
    System.out.println(); 
    
    System.out.println("========== ALL PATTERNS COMPLETED ==========");
}
}