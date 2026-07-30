package PatternProblems;

public class PatternTwo {
    public static void main(String[] args) {
        int n = 4;

        for (int row = 1; row <=n ; row++) {
//            space
            int space = row - 1;
            for (int col = 1; col <= space; col++) {
                System.out.print("   ");
            }
            int star = 2 * n -row ;
            for (int col = 1; col<=star - space; col++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
