package dbuu;
import java.util.Scanner;

public class party_org {
    public static void main(String[] args) {
        int n = 3;
        int arr[][] = new int[n][32];
        Scanner sc = new Scanner(System.in);

        for(int i=0; i<n; i++){
            System.out.println("Provide a date :- ");
            for(int j=0; arr[i][j] !=0; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
    }
}
