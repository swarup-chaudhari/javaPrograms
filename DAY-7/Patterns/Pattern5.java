package Patterns;

import java.util.Scanner;

public class Pattern5 {
  public static void main(String[] args) {
    int i,j,k;
    int size=4;
    for(i=1;i<=size;i++){
      for(j=size-i;j>0;j--){
        System.out.print(" ");
      }
      for(k=1;k<=i;k++){
        System.out.print("* ");
      }
      System.out.println();
    }
    
  }

}
