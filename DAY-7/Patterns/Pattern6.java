package Patterns;

public class Pattern6 {
    public static void main(String[] args) {

        int size = 5;

        for (char ch = 'E'; ch >= 'A'; ch--) {
            for (char j = 'A'; j <= ch; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }

    }
}
