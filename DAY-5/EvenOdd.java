import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        int a;
        System.out.println("Enter First Number : ");
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        System.out.println("The Number is : "+a);
        if (a%2==0) {
            System.out.println("Even Number");
            
        }
        else{
            System.out.println("Odd Number");
        }

    }
}


