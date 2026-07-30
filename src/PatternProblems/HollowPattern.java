package PatternProblems;

public class HollowPattern {
    public static void main(String[] args) {
        int n =3;

        for (int row = 1; row <=n ; row++) {
//            star
            for (int col = 1; col <=4 ; col++) {
                if (row ==1 || row ==n ){
                    System.out.print(" * ");
                }
                else {
                    if (col==1 || col==4){
                    System.out.print(" * ");
                }else {
                        System.out.print("   ");
                    }
                }
            }System.out.println();
        }


    }
}

