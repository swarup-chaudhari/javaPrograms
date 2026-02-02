enum DayPattern {
    MODNAY(1), TUESDAY(2), WEDNESDAY(3), THURSDAY(4), FRIDAY(5), SATURDAY(6), SUNDAY(7);

    int stars;

    DayPattern(int stars) {
        this.stars = stars;
    }

}

public class EnumDayStarPatternDemo {
    public static void main(String[] args) {
        DayPattern d1 = DayPattern.WEDNESDAY;
       

        for (int i = 1; i <= d1.stars; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

    }
}
