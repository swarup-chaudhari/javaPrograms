import java.util.Scanner;
public class UserInput {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        int a;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number :");
        a=sc.nextInt();
        System.out.println("Number is : " +a);

        if (a>0) {
            System.out.println("Positive Number");
            
        }
        if(a<0){
            System.out.println("Negative Number");
        }
       

    }

     
}