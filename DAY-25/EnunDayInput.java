import java.util.Scanner;

public class EnunDayInput {
    enum StarDays {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    }

    public static void main(String[] args) {
        String day;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Day : ");
        day = sc.nextLine();
        System.out.println("The Day is : " + day);

        StarDays currentDay = StarDays.valueOf(day);

        int stars = currentDay.ordinal() + 1;

        for (int i = 1; i <= stars; i++) {
            System.out.print("* ");
        }
        System.out.println(" ");

    }
}
