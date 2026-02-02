import java.util.Scanner;

public class AddTwoDArray {
    public static void main(String[] args) {
        int i,j,size;
        System.out.println("Enter Size : ");
        Scanner sc=new Scanner(System.in);
        size=sc.nextInt();
        int arr1[][]=new int[size][size];
        int arr2[][]=new int[size][size];
        int sum[][]=new int[size][size];
        
        System.out.println("Enter First Array Elements : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Display First Array : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                System.out.print(arr1[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Enter Second Array Elements : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                arr2[i][j]=sc.nextInt();
            }
        }
        System.out.println("Display Second Array : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                System.out.print(arr2[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Sum of an Array is : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                sum[i][j]=arr1[i][j]+arr2[i][j];
            }
        }
        System.out.println("Display sum");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
      
        
    }

}
