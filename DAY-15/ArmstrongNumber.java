import java.util.Scanner;

public class ArmstrongNumber {
   public static void main(String[] args) {
    int num,rem;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Number : ");
    num=sc.nextInt();
    System.out.println("The Number is :  "+num);
    int sum=0;
    int temp=num;

    while(temp>0){
        rem=temp%10;
        sum=sum+(rem*rem*rem);
        temp=temp/10;
    }
    if(num==sum){
        System.out.println("Aremstrong Number : ");
    }
    else{
        System.out.println("Not Armstrong Nubmer");
    }



   } 
}
