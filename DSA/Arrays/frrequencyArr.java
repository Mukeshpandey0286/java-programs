package DSA.Arrays;
// in this code we learn about frequency array which means we have to go in index of freq[nums[index]] and increment their if the increment is greter then one that means their exist a no many times else this is unique value
import java.util.Scanner;

public class frrequencyArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,22,3,4,5,62,};
        int freq[] = makeFreqArray(arr);
        System.out.println("Enter number of Querry :-");
        int q = sc.nextInt();
        while (q>0) {
            System.out.println("Enter you number for search :-");
            int a = sc.nextInt();
            if(freq[q] > 0){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
            q--;
            sc.close();
        }
        
    }

    static int[] makeFreqArray(int arr[]){
        int freq[] = new int[100002];
        for(int i=0; i<arr.length; i++){
            freq[arr[i]]++;
        }
        return freq;
    }
}
