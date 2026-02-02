enum Days {
    Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
}

public class EnumSwitchDemo {
    public static void main(String[] args) {
        Days today = Days.Thursday;

        switch (today) {
            case Monday:
                System.out.println("Monday");
                break;
            case Tuesday:
                System.out.println("Tuesday");
                break;
            case Wednesday:
                System.out.println("Wednesday");
                break;
            case Thursday:
                System.out.println("Thursday");
                break;
            default:
                System.out.println("Invalid name ");

        }
    }
}
