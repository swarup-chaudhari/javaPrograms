import java.util.Scanner;
public class Question1 {
    public static void main(String[] args) {
        int num1,num2;
        String operator;
        System.out.println("Enter First Number : ");
        System.out.println("Enter Second Number : ");
        System.out.println("Enter Your Choice");
        Scanner sc=new Scanner(System.in);
        num1=sc.nextInt();
        num2=sc.nextInt();
        operator=sc.next();
        System.out.println("The First Number is : "+num1);
        System.out.println("The Second Numberc is : "+num2);
        System.out.println("Entered Operator is : "+operator);

        switch(operator){
            case "+":System.out.println("The Additions is: " +(num1+num2));break;
            case "-":System.out.println("The Subtraction  is: "+(num1-num2));break;
            case "*":System.out.println("The Multiplications is: "+(num1*num2));break;
            case "/":System.out.println("The Division is: "+(num1/num2));break;
            case "%":System.out.println("The Additions is: "+(num1%num2));break;
            default:System.out.println("Invalid Operator");
        }
    }
    
}
