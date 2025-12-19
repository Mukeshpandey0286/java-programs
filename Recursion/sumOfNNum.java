package Recursion;

public class sumOfNNum {
    public static void main(String[] args) {
       int ans = sumOfN(3, 0);
       System.out.println(ans);

       sumPrint(3, 0);

       System.out.println(functionalRecursionSum(3));
    }

    public static int sumOfN(int n, int sum){
        if(n<1)
        return sum;

       return sumOfN(n-1, sum+n);
        // return sum;
    }

    public static void sumPrint(int n, int sum){
        if(n<1){
            System.out.println(sum);
            return;
        }

        sumPrint(n-1, sum+n);
    }

    public static int functionalRecursionSum(int n){
        if (n == 0) {
            return 0;
        }

        return n+ functionalRecursionSum(n-1);
    }
}
