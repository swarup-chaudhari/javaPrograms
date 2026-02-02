import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        int i, j, size;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size : ");
        size = sc.nextInt();

        int arr[][] = new int[size][size];

        System.out.println("Enter Matrix Elements : ");
        for (i = 0; i < size; i++) {
            for (j = 0; j < size; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Display Matrix : ");
        for (i = 0; i < size; i++) {
            for (j = 0; j < size; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Display Diagonal Elements : ");
        for (i = 0; i < size; i++) {
            for (j = 0; j < size; j++) {
                if (i == j) {
                    System.out.print(arr[i][j] + " ");
                }
            }
        }
    }
}
