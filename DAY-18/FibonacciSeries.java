import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        int i, size;
        int a = 0;
        int b = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Size : ");
        size = sc.nextInt();

        System.out.println("The Size is : " + size);
        System.out.println("The Fibonacci Series is : ");
        int next;
        
        for (i = 1; i <= size; i++) {
            System.out.print(a+" ");
            next = a + b;
            a = b;
            b = next;

        }
    }
}
