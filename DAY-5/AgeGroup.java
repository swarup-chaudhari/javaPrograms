import java.util.Scanner;
public class AgeGroup {
    public static void main(String[] args) {
        int age;
        System.out.println("Enter Age : ");
        Scanner sc=new Scanner(System.in);
        age=sc.nextInt();
        System.out.println("Age is : "+age);

        if(age<13){
            System.out.println("Children");
        }
        else if(age>=13 && age<25){
            System.out.println("Young");
        }
        else if(age>=25 && age<60){
            System.out.println("Adult");
        }
        else{
            System.out.println("Senior");
        }

      
        
    }
    
}
