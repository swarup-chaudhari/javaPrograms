import java.util.Scanner;

public class ThrowDemo2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = sc.nextInt();

        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        try {
            if (isPrime) {
                throw new ArithmeticException("Prime Number");
            }
            System.out.println("Not Prime Number");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
