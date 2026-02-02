import java.util.Scanner;
public class Example4 {
   public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <=n; i++) {
            fact = fact * i;

        }
        return fact;
    }

    public static void main(String[] args) {
        int num;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number :");
        num=sc.nextInt();
        System.out.println("The Number is : "+num);
        System.out.println(factorial(num));
        

    }
}
