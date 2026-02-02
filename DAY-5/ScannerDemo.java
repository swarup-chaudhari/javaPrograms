import java.util.Scanner;
public class ScannerDemo {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        int a,b;
        System.out.println("Enter First Number : ");
        System.out.println("Enter Second Number : ");
        Scanner scanner=new Scanner(System.in);
        a=scanner.nextInt();
        b=scanner.nextInt();
        System.out.println("First Number is : "+a);
        System.out.println("Second Number is : "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping : "+a+" "+b);
    
    
    }    
}
