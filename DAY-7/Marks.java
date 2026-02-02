import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        int marks;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks");
        marks = sc.nextInt();
        if (marks <= 34) {
            System.out.println("Fail");
        } else if (marks >= 35 && marks <= 50) {
            System.out.println("Pass");
        } else if (marks >= 51 && marks <= 70) {
            System.out.println("First Class");

        } else if (marks >= 71 && marks <= 90) {
            System.out.println("First Class With Distinction");

        } else if (marks >= 91 && marks <= 100) {
            System.out.println("Grade A");

        } else {
            System.out.println("Invalid Grade");

        }

    }
}
