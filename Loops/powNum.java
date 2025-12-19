package Loops;
public class powNum {
   public static void main(String[] args) {
    int a = 2, b = 4;
    int pow = a;
    for(int i=1; i<b; i++){
        pow *= a;
    }
    System.out.println(pow);
   } 
}
