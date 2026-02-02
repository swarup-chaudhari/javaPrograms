import java.util.Scanner;
public class ThreeFor {
    public static void main(String[] args) {
        int i,j,k,size,row,col;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size ");
        size=sc.nextInt();
        System.out.println("The Size is : "+size);
       
        System.out.println("Enter number of rows are :");
        row=sc.nextInt();
        System.out.println("The rows are :"+row);
       
        System.out.println("Enter number of cols are :");
        col=sc.nextInt();
        System.out.println("The col are :"+col);
       
        int arr[][][]=new int[size][size][size];
        for(i=0;i<size;i++){
            for(j=0;j<row;j++){
                for(k=0;k<size;k++){
                    arr[i][j][k]=sc.nextInt();
                }
            }
        }

        System.out.println("Display Elements ");
        for(i=0;i<size;i++){
            for(j=0;j<size;j++){
                for(k=0;k<size;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
        }

    }
}
