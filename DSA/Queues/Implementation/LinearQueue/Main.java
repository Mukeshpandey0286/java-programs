package DSA.Queues.Implementation.LinearQueue;

public class Main {
    public static void main(String[] args) {
        Queue queue = new Queue();

        queue.enqueue(0);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.print();
        
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Peek element: " + queue.peek());  
        System.out.println("Queue size: " + queue.size());
        queue.print();
    }
}
