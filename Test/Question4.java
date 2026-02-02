import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        int num;
        System.out.println("Enter Number : ");
        Scanner sc=new Scanner(System.in);
        num=sc.nextInt();
        System.out.println("The Number is : "+num);
        boolean isPrime=true;
        if (num<=1) {
            isPrime=false;
            }
            else{
                for(int i=2;i<=num/2;i++){
                    if (num%i==0) {
                        isPrime=false;
                        break;
                        
                    }

                }
            }

            if (isPrime) {
                System.out.println(num + " is Prime");
                
            }
            else{
                System.out.println(num +" is not Prime ");
            }
            
       
        

    }
}
