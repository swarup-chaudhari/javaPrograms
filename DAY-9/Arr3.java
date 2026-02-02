import java.util.Scanner;
public class Arr3 {
    public static void main(String[] args) {
        int size,i;
        System.out.println("Enter Size");
        Scanner sc=new Scanner(System.in);
        size=sc.nextInt();
        // sc.nextLine();
        System.out.println("The Size is : "+size);
        String arr[]=new String[size];
        for(i=0;i<size;i++){
            arr[i]=sc.next();
        }
        System.out.println("Name is : ");
        for(i=0;i<size;i++){
            System.out.println(arr[i]);
        }

        
    }
    
}
