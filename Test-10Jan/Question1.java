import java.util.Scanner;

import javax.sound.midi.SysexMessage;

public class Question1 {
    public static void main(String[] args) {
        char ch;
        System.out.println("Enter Alphabet : ");
        Scanner sc = new Scanner(System.in);
        ch = sc.next().charAt(0);
        System.out.println("The Alphabet is : " + ch);

        if (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
            System.out.println("Alphabet is Vowel  : " + ch);
        } else {
            System.out.println("Alphabet is Consonant");
        }

    }
}
