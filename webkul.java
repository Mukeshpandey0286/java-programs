
public class webkul {
    public static void main(String[] args) {
        int N=5;
        int n=N/2+1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=N+n-i;j++)
            System.out.print(" ");
            for(int j=1;j<=2*i-1;j++)
            System.out.print("*");
             System.out.println();
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=N;j++)
            System.out.print(" ");
            for(int j=1;j<=N;j++){
                if(j==1 || j==N)
                System.out.print("@");
                else 
                System.out.print(" ");
            }
            System.out.println();
        }
        int star=N;
        int spaces=N;
        for(int i=1;i<=n;i++){
            for(int j=1;j<i;j++)
            System.out.print(" ");
            for(int j=1;j<=star;j++)
            System.out.print("*");
            
            for(int j=1;j<=spaces;j++)
            {
                if(i==1 && (j==1 || j==spaces))System.out.print("@");
                else
            System.out.print(" ");
            }
            
            for(int j=1;j<i;j++)
            System.out.print(" ");
            for(int j=1;j<=star;j++)
            System.out.print("*");
            
            spaces+=2;
            star-=2;
            System.out.println();
}
        }    
}
