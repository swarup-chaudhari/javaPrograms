import java.util.Scanner;

public class Example5 {
    public static int Average(int total) {
        return total / 5;

    }

    public static void main(String[] args) {
        int sub1, sub2, sub3, sub4, sub5;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Sub marks: ");
        sub1 = sc.nextInt();
        sub2 = sc.nextInt();
        sub3 = sc.nextInt();
        sub4 = sc.nextInt();
        sub5 = sc.nextInt();
        System.out.println("Display Marks : ");
        System.out.println(sub1);
        System.out.println(sub2);
        System.out.println(sub3);
        System.out.println(sub4);
        System.out.println(sub5);
        int total = sub1 + sub2 + sub3 + sub4 + sub5;
        System.out.println("The Total is : ");
        System.out.println(total);
        int avg = total / 5;
        System.out.println("The Average is : ");
        System.out.println(Average(avg));

    }
}
