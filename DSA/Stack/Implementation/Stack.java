package DSA.Stack.Implementation;

class Stack {
    private static final int default_size = 10;
    private int top;
    protected int[] arr;

    public Stack() {
        this(default_size);
        top = -1;
    }

    public Stack(int size){
        this.arr = new int[size];
    }

    public void push(int element) throws Exception{
        if (isFull()) {
            throw new Exception("Stack is full!! You cant push more elements...");
        }
        arr[++top] = element;
    }

    public boolean isFull(){
        return top == arr.length - 1;
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top];
    }

    // Prints all elements of the stack
    void print() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
