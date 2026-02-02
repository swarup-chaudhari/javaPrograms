import java.util.Scanner;

public class StringPalindrome {
    public static void main(String[] args) {
        String str;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String : ");
        str=sc.next();
        System.out.println("The String is : "+str);

        String rev="";
        for(int i=str.length()-1;i>=0;i--){
            rev=rev+str.charAt(i);
        }

        if (str.equals(rev)) {
            System.out.println("Palindrome String  ");
        }
        else{
            System.out.println("Not Palindrome String ");
        }
            
    }
}
