import java.util.Scanner;
public class Desceding {
    public static void main(String[] args) {
        int i,j,size,temp;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size : ");
        size=sc.nextInt();
        System.out.println("The Size is : "+size);
        int arr[]=new int[size];
        System.out.println("Enter Array Elements ");
        for(i=0;i<size;i++){
            arr[i]=sc.nextInt();        
        }
        System.out.println("Descending Array Elements : ");
        for(i=0;i<size;i++){
            for(j=i+1;j<size;j++){
                if (arr[i]<arr[j]) {
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                    
                }
            }
        }
        System.out.println("Display Array : ");
        for(i=0;i<size;i++){
            System.out.println(arr[i]);
        }

    }
}
