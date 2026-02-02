import java.util.Scanner;
public class Arr1 {
    public static void main(String[] args) {
        int size,i;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size");
        size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Size is : "+size);
        for(i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Display Array : ");
        for(i=size-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
    
}
