enum Level {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5);

    int stars;

    Level(int stars) {
        this.stars = stars;
    }

}

public class EnumStarPatern {
    public static void main(String[] args) {
        Level level = Level.FIVE;

        for (int i = 1; i <= level.stars; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println("");
        }

    }
}
