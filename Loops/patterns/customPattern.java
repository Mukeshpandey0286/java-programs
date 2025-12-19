package Loops.patterns;

public class customPattern {
    public static void main(String[] args) {
        int n = 78;

        while(n>0){
                for(int i=1; i<=3; i++){
                    if(n==0)
                    break;
            for(int j=0; j<i; j++){
                System.out.print("* ");
            }
            n--;
            System.out.println();    
                }

                for(int i=2; i>=1; i--){
                    if(n==0)
                    break;
            for(int j=0; j<i; j++){
                System.out.print("* ");
            } 
            n--;
            System.out.println();   
                }
        }
    }
}
