package Loops.patterns;

public class rectanglePattern {
    public static void main(String[] args) {
        int row = 4, col = 10;
        for(int i=0; i<=row; i++){
            for(int j =0; j<col; j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
