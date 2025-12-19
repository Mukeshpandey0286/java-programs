package DSA.Stack.Implementation;

public class Main {
    public static void main(String[] args) throws Exception{
        // Stack stack = new Stack(2);
        // stack.push(10);
        // stack.push(20);
        // stack.push(30);
        // stack.print(); 

        // System.out.println("Top element is: " + stack.peek());  

        // System.out.println("Popped element: " + stack.pop());  
        // System.out.println("Popped element: " + stack.pop()); 
        // stack.print();  

        // System.out.println("Top element is: " + stack.peek());  

        DynamicStack stack = new DynamicStack(2);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.print(); 
    }
}
