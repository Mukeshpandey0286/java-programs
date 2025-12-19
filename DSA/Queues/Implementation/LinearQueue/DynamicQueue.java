package DSA.Queues.Implementation.LinearQueue;

public class DynamicQueue extends Queue {

    public DynamicQueue(){
        super();
    }

    public DynamicQueue(int size){
        super(size);
    }

    @Override
    public void enqueue(int x){
         // If the queue is full, resize the array
         if (rear == arr.length - 1) {
            resize();
        }
        super.enqueue(x); 
    }

    private void resize() {
        int newSize = arr.length * 2; // Double the size of the array
        int[] newArr = new int[newSize]; 
        
        for (int i = front; i <= rear; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr; 
        System.out.println("Queue resized to: " + newSize);
    }
}
