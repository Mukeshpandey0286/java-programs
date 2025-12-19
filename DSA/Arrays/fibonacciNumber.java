package DSA.Arrays;
// in this code we have to give fabbanacci series from 0 to n
public class fibonacciNumber {
        public static int fib(int n) {
            if(n == 0){
                return 0;
            }else if(n <= 2){
                return 1;
            }
            int[] arr = new int[n];
            arr[0] = 0;
            arr[1] = 1;
            for(int i=2; i<n; i++){
                arr[i] = arr[i-1] + arr[i-2];
               
            }
           
            return arr[n-1];
        }
        public static void main(String[] args) {
            int n = 8;
            int res = fib(n);
            System.out.println(res);
            
        }
    }
