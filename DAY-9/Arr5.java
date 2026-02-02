import java.util.Scanner;
import java.util.Scanner;

public class Arr5 {
    public static void main(String[] args) {
        int i, size;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size : ");
        size = sc.nextInt();
        System.out.println("Size is  : " + size);
        int arr[] = new int[size];
    

        for (i = 0; i < size; i++) {
            arr[i]=sc.nextInt();

        }
        int largestNum=arr[0];
        for(i=0;i<size;i++){
            if (arr[i]>largestNum) {
                largestNum=arr[i];
            }
        }
         System.out.println("The Largest Number is : "+largestNum);
    }
}
