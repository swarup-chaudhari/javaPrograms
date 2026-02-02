import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        int i, j, size;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size : ");
        size = sc.nextInt();
        System.out.println("The Size is : " + size);
        for (i = 0; i < size; i++) {
            for (j = 0; j < size; j++) {
                if (i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();

        }

    }
}
