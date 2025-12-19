package Recursion;

public class powerOfNumber {

    // static int pow(int q, int p){ // time complexity -- o(p) q^p
    //     if(p == 0) return 1;

    //     return pow(q, p-1) * q;
    // }

    static int pow(int q, int p){

        if(p == 0) return 1;

           int smalAns = pow(q, p/2);
        if(p%2 == 0){
            return smalAns * smalAns;
        }else{
            return smalAns * smalAns * q;
        }
    } 

    public static void main(String[] args) {
        System.out.println(pow(2, 8));
    }
}
