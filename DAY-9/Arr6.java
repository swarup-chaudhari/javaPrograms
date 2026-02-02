import java.util.Scanner;
public class Arr6 {
    public static void main(String[] args) {
        int i,size;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size");
        size=sc.nextInt();
        System.out.println("The Size is : "+size);
        int arr[]=new int[size];
        for(i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int smallestNum=arr[0];
        for(i=0;i<size;i++){
            if (arr[i]<smallestNum) {
                smallestNum=arr[i];
            }
        }
        System.out.println("The Smallest Number is : "+smallestNum);
    }
}
