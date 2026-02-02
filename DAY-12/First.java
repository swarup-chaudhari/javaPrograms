import java.util.Scanner;

public class First {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        num = sc.nextInt();
        int original = num;
        int rev = 0;

        while (num != 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }
        if (original == rev) {
            System.out.println(" is palindorme");

        } else {
            System.out.println( " is not palindrome");
        }

    }
}