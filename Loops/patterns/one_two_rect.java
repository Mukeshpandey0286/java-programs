package Loops.patterns;

public class one_two_rect {
    public static void main(String[] args) {
        int r = 5, c = 5;
        for(int i =1; i<= r; i++){
            for(int j =0; j <= c; j++){
                if((i + j) % 2 == 0 ){
                    System.out.print(1);
                }else{
                    System.out.print(2);
                }
            }
            System.out.println();

        }
    }
}
