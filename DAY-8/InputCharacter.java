import java.util.Scanner;

public class InputCharacter {
    public static void main(String[] args) {
        String str;
        int idx;
        System.out.println("Enter String");
        System.out.println("Enter index number");
        Scanner sc = new Scanner(System.in);
        str = sc.next();
        idx=sc.nextInt();
        System.out.println("The String is : " + str);
        System.out.println("Index value is : "+idx);
        char ch=str.charAt(idx);
        System.out.println(ch);

    }

}
