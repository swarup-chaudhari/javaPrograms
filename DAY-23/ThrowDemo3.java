import java.util.Scanner;

public class ThrowDemo3 {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        num = sc.nextInt();
        System.out.println("The Number is : " + num);

        if (num % 2 == 0) {
            throw new ArithmeticException("Even Number");

        }
        System.out.println("Odd Number");

    }
}
