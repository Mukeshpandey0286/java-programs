package OOPS_Conceept.Classes;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value of a :- ");
        int a = sc.nextInt();
        System.out.println("Enter a value of b :- ");
        int b = sc.nextInt();
        calc c = new calc(a,b);
        System.out.println("sum is :- " + c.sum() + "\nsub is :- " + c.sub() + "\nmul is :- " + c.mul() + "\ndiv is :- " + c.div());
 
    }
}

class calc{
    private long a; 
    private long b; 

    public calc(){
        a = 10;
        b = 20;
    }
    public calc(long a, long b){
        this.a = a;
        this.b = b;
    }
    public void setValue(long a, long b){
        this.a = a;
        this.b = b;
    }
    public long getValueA(){
        return a;
    }
    public long getValueB(){
        return b;
    }
    public long sum(){
        long ans = a + b;
        return ans;
    }
    public long sub(){
        long ans = a - b;
        return ans;
    }
    public long mul(){
        long ans = a * b;
        return ans;
    }
    public long div(){
        long ans = a / b;
        return ans;
    }

}
