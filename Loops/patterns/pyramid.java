package Loops.patterns;

public class pyramid {
    public static void main(String[] args) {
        int row = 5;
        for(int i=1; i<=row; i++){
            // print white spaces

            for(int j=1; j<= row-i; j++){
                System.out.print(" ");
            }
            // print [2*i-1] stars
            for(int k=1; k<=2*i-1; k++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
