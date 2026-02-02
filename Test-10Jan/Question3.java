import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        int i,size;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size");
        size=sc.nextInt();
        System.out.println("The Size is : "+size);
        int arr[]=new int[size];
        System.out.println("Enter Array Elements : ");
        for(i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Display Array");
        for(i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        arr[3]=5;
        System.out.println("Array After Adding 5 ");
        for(i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
