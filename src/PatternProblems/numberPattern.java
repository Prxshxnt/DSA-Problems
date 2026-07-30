package PatternProblems;

public class numberPattern {
    public static void main(String[] args) {
        int n =15;
        for (int row = 1; row <=n ; row++) {

            for (int col = 1; col <=row ; col++) {
                System.out.print(col+" ");
            }
            for (int col = 1; col <= n-1 ; col++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
