package Loops.patterns;

public class center1 {
    public static void main(String[] args) {
        int r = 5, c = 9;
        for(int i=1; i<=r; i++){
            for(int j= r-1; j<=1; j--){
                System.out.print(" ");
            }
            
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }

            for (int j = 2; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
