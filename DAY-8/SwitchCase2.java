import java.util.Scanner;
public class SwitchCase2 {
    public static void main(String[] args) {
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First Number : ");
        System.out.println("Enter Second Number : ");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("First Number is : "+a);
        System.out.println("Second Number is: "+b);
        int operation=1;

        switch(operation){
            case 1:System.out.println("The Addition is : "+a+b);
            case 2:System.out.println("The Subtraction is : "+(a-b));
            case 3:System.out.println("The Multiplication is : "+(a*b));
            case 4:System.out.println("The division is : "+a/b);break;
            default:System.out.println("Invalid Operation");
        }
        
    }
    
}
