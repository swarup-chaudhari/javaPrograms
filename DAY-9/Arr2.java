import java.util.Scanner;
public class Arr2 {
    public static void main(String[] args) {
        int sum=0;
        int size,i;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size ");
        size=sc.nextInt();
        System.out.println("Size is :"+size);
        int arr[]=new int[size];
        for(i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array is : ");
        for(i=0;i<size;i++){
           System.out.println(arr[i]);
           sum=sum+arr[i];
        }
        System.out.println("The Sum is "+sum);
        
    }
    
}
