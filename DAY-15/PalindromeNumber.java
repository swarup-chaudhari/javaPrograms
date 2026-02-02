import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        int num,rem;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number : ");
        num=sc.nextInt();
        System.out.println("The Number is :"+num);
        int temp=num;
        int sum=0;

        while (temp>0) {
            rem=temp%10;
            sum=sum*10+rem;
            temp=temp/10;
        }
        if(num==sum){
            System.out.println("Palindrome Number ");
        }
        else{
            System.out.println("Not Palindrome Number ");
        }

    }
}
