public class Pattern2 {
    public static void main(String[] args) {
        int i, j;
        int n = 4;

        for (i = 1; i <= 4; i++) {
            for (int s = i; s < n; s--) {
                System.out.print(" ");
            }
            for (j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == i) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

    }
}
