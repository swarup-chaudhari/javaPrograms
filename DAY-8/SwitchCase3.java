import java.util.Scanner;
public class SwitchCase3 {
    public static void main(String[] args) {
        String weather;
        int choice;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Weather Name  : ");
        System.out.println("Enter Choice between 1-3 : ");
        weather=sc.next();
        choice=sc.nextInt();
        System.out.println("Weather Name is : "+weather);
        System.out.println("Entered Choice Number : "+choice);
        switch(choice){
            case 1:System.out.println("Rainy Season");break;
            case 2:System.out.println("Winter Season");break;
            case 3:System.out.println("Summer Season");break;
            default:System.out.println("Invalid Choice");
        }
        
    }
    
}
