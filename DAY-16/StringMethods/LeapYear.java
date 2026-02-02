import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {
        int year;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Year : ");
        year = sc.nextInt();
        System.out.println("The Year is " + year);

        if ((year % 4 == 0 && year % 100 != 0) || (year % 4 == 0)) {
            System.out.println("Leap Year");

        } else {
            System.out.println("Not a Leap Year");
        }

    }
}
