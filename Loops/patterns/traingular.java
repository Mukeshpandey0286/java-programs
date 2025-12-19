package Loops.patterns;

import java.util.Scanner;

public class traingular {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter your");
        // int range = sc.nextInt();
        int row = 5;
        row: for(int i=0; i<=row; i++){
          col:  for(int j=0; j<=i; j++){
                    System.out.print("*");
            }
            System.out.println();
        }
        row: for(int i=0; i<=row; i++){
            col:  for(int j=0; j<=(row+1-i); j++){
                      System.out.print("*");
              }
              System.out.println();
          }
    }
}
