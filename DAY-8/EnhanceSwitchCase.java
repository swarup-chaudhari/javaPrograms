public class EnhanceSwitchCase {
    public static void main(String[] args) {
        int season = 1;

        switch (season) {
            case 1 -> System.out.println("Rainy");
            case 2 -> System.out.println("Winter");
            case 3 -> System.out.println("Summer");
            default -> System.out.println("Invalid Season");
        }

    }
}
