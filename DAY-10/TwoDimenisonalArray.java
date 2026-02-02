import java.util.Scanner;
public class TwoDimenisonalArray {
    public static void main(String[] args) {
        int i,j,size;
        System.out.println("Enter Size : ");
        Scanner sc=new Scanner(System.in);
        size=sc.nextInt();
        System.out.println("The Size is : "+size);
        int arr[][]=new int[size][size];
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Display Two Dimensioanl Array : ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        
      

      
    }
}
