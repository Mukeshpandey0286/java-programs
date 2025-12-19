package DSA.Queues.Implementation.LinearQueue;

public class Queue {
   private static final int default_size = 10;
   int front, rear;
   protected int arr[];

   public Queue(){
   this(default_size);
   }

   public Queue(int size){
      front = -1;
      rear = -1;
      this.arr = new int[size];
   }

   void enqueue(int x){
    if (rear == arr.length -1) {
      System.out.println("Queue is full!");
      return;
    }
    if (front == -1) {
      front = 0;
  }
    arr[++rear] = x;
   }

   int dequeue(){
      if (isEmpty()) {
         System.out.println("Queue is empty!!");
         return -1;
      }

      int elem = arr[front];

      if (front == rear) {
         front = -1;
         rear = -1;
     } else {
         front++;
     }

      return elem;
   }

   int peek(){
      if (isEmpty()) {
         System.out.println("Queue is empty!!");
         return -1;
     }

      return arr[front];
   }

   boolean isEmpty(){
      return front == -1;
   }

   int size(){
      if (isEmpty()) {
         System.out.println("Queue is empty!!");
         return 0;
      }
      return rear - front + 1;
   }

   void print(){
      if (isEmpty()) {
         System.out.println("Queue is empty!!");
         return;
     }
     System.out.print("Queue elements: ");
      for(int i=front; i<=rear; i++){
         System.out.print(arr[i] + " ");
      }
      System.out.println();
   }
}
