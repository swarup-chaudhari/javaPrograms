package Patterns;

public class Pattern8 {
    public static void main(String[] args) {
        int i,j,k;
        int n=4;
        for(i=1;i<=4;i++){
            for(j=n-i;j>0;j--){
                System.out.print(" ");
            }
            for(k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
    
}
