import java.util.Scanner;
public class TransposeArray {
    public static void main(String[] args) {
        int i,j,size;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size : ");
        size=sc.nextInt();
        System.out.println("The Size is  : "+size);
        int arr[][]=new int[size][size];
        int transpose[][]=new int[size][size];
        System.out.println("Enter Array Element : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        //transpose logic
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                 transpose[j][i]=arr[i][j];
            }
        }
        System.out.println("Original Array  : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println(" ");
        }
         System.out.println("Transpose Array");
         for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println(" ");
         }
       


        

    }
    
}
