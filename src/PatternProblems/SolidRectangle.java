package PatternProblems;

public class SolidRectangle {
    public static void main(String[] args) {
        int n = 5;
//        for (int row = 1; row <=n ; row++) {
//            column in each row = 5
//            for (int col = 1; col <=5 ; col++) {
//                System.out.print(" * ");
//            }
//            System.out.println();

//        for (int row = 0; row <=n ; row++) {
//            for (int col = 0; col <row ; col++) {
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }

//        for (int row = 1; row <=n-row ; row++) {
//            for (int col = 1; col <=n-row ; col++) {
//                System.out.print("   ");
//            }
//
//            for (int col = 1; col <=5 ; col++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        for (int row = 1; row <=n ; row++) {
            for (int col = 1; col <=n-row +1  ; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
