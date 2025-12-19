package NumberSysmtem.DeciToBinary;

public class prog1 {
    public static void main(String[] args) {
        System.out.println("ans : "+ deciToBinary(13));
        
    }

    public static int deciToBinary(int num){
        int a = num;
        int ans = 0, i=0;
        while (a > 0) {
            int rem = a % 2;
            a /= 2;
            ans += rem * power(i);
            i++;
        }
        return ans;
    }
    static int power(int i){
        int ans =1;
        for(int j=1;j<=i;j++){
            ans = ans * 10;
        }
        return ans;
    }
}