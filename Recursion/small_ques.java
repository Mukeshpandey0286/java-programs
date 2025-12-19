package Recursion;

public class small_ques {
public static void main(String[] args) {
    // printName(1, 5);
    // printOnetoN(1,8);
    System.out.println(fact(4));
}

public static void printName(int i, int times){
    if (i > times) {
        return;
    }

    printName(i+1, times);
    System.out.println("mukesh");
}

public static void printOnetoN(int i,int n){
    if(i > n){
        return;
    }

    printOnetoN(i,n-1);
    System.out.println(n);
}

public static int fact(int n){
    if (n == 1) return 1;

    int ans = n * fact(n-1);
    return ans;
}
}