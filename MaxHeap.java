// import java.util.ArrayList;
// import java.util.List;

// public class MaxBinaryHeap<T extends Comparable<? super T>> {
//     private static final int DEFAULT_CAPACITY = 10;
//     private int currentSize;  // Number of elements in heap
//     private T[] array;        // The heap array

//     // Constructor
//     public MaxBinaryHeap() {
//         currentSize = 0;
//         array = (T[]) new Comparable[DEFAULT_CAPACITY + 1];
//     }

//     // Insert into the heap
//     public void insert(T x) {
//         if (currentSize == array.length - 1) {
//             enlargeArray(2 * array.length);
//         }

//         // Percolate up
//         int hole = ++currentSize;
//         for (array[0] = x; x.compareTo(array[hole / 2]) > 0; hole /= 2) {
//             array[hole] = array[hole / 2];
//         }
//         array[hole] = x;
//     }

//     // Return the max item without removing it
//     public T findMax() {
//         if (isEmpty()) {
//             throw new RuntimeException("Heap is empty");
//         }
//         return array[1];
//     }

//     // Remove the maximum item (the root), and return it
//     public T deleteMax() {
//         if (isEmpty()) {
//             throw new RuntimeException("Heap is empty");
//         }

//         T maxItem = findMax();
//         array[1] = array[currentSize--];
//         percolateDown(1);

//         return maxItem;
//     }

//     // Check if heap is empty
//     public boolean isEmpty() {
//         return currentSize == 0;
//     }

//     // Make the heap logically empty
//     public void makeEmpty() {
//         currentSize = 0;
//     }

//     // Private methods

//     // Percolate down in the heap
//     private void percolateDown(int hole) {
//         int child;
//         T tmp = array[hole];

//         for (; hole * 2 <= currentSize; hole = child) {
//             child = hole * 2;
//             if (child != currentSize && array[child + 1].compareTo(array[child]) > 0) {
//                 child++;
//             }
//             if (array[child].compareTo(tmp) > 0) {
//                 array[hole] = array[child];
//             } else {
//                 break;
//             }
//         }
//         array[hole] = tmp;
//     }

//     // Build the heap from an array of items
//     private void buildHeap() {
//         for (int i = currentSize / 2; i > 0; i--) {
//             percolateDown(i);
//         }
//     }

//     // Enlarge the heap array
//     private void enlargeArray(int newSize) {
//         T[] old = array;
//         array = (T[]) new Comparable[newSize];
//         System.arraycopy(old, 0, array, 0, old.length);
//     }

//     // Return nodes with keys greater than a specified value
//     public List<T> getNodesGreaterThan(T key) {
//         List<T> result = new ArrayList<>();
//         for (int i = 1; i <= currentSize; i++) {
//             if (array[i].compareTo(key) > 0) {
//                 result.add(array[i]);
//             }
//         }
//         return result;
//     }
// }

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MaxHeap<T extends Comparable<? super T>> {
    private static final int DEFAULT_CAPACITY = 10;
    private int size;
    private T[] heap;

    // Constructor
    public MaxHeap() {
        this(DEFAULT_CAPACITY);
    }

    // Constructor with capacity
    public MaxHeap(int capacity) {
        heap = (T[]) new Comparable[capacity];
        size = 0;
    }

    // Insert element (percolate up)
    public void insert(T value) {
        if (size == heap.length - 1) {
            enlargeArray(heap.length * 2 + 1); // Expand the array when capacity is exceeded
        }

        // Percolate up
        int hole = ++size;
        heap[0] = value; // Temporary item for easier comparisons

        while (value.compareTo(heap[hole / 2]) > 0) {
            heap[hole] = heap[hole / 2];
            hole /= 2;
        }
        heap[hole] = value;
    }

    // Delete maximum element (percolate down)
    public T delete() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        T maxItem = heap[1]; // Root is the max element in a MaxHeap
        heap[1] = heap[size--]; // Move last element to root and reduce size
        percolateDown(1);

        return maxItem;
    }

    // Helper method to percolate down (restoring heap property)
    private void percolateDown(int hole) {
        int child;
        T tmp = heap[hole];

        while (hole * 2 <= size) {
            child = hole * 2;
            // Choose the larger child
            if (child != size && heap[child + 1].compareTo(heap[child]) > 0) {
                child++;
            }
            // Percolate down the larger child if necessary
            if (heap[child].compareTo(tmp) > 0) {
                heap[hole] = heap[child];
            } else {
                break;
            }
            hole = child;
        }
        heap[hole] = tmp;
    }

    // Method to return list of elements greater than "key"
    public List<T> getElementsGreaterThan(T key) {
        List<T> result = new ArrayList<>();
        findElementsGreaterThan(1, key, result);
        return result;
    }

    // Helper method to recursively find elements greater than "key"
    private void findElementsGreaterThan(int index, T key, List<T> result) {
        if (index <= size && heap[index].compareTo(key) > 0) {
            result.add(heap[index]);
            findElementsGreaterThan(index * 2, key, result);       // Check left child
            findElementsGreaterThan(index * 2 + 1, key, result);   // Check right child
        }
    }

    // Check if the heap is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Helper method to enlarge the heap array when capacity is exceeded
    private void enlargeArray(int newSize) {
        T[] old = heap;
        heap = (T[]) new Comparable[newSize];
        System.arraycopy(old, 0, heap, 0, old.length);
    }
}


class Main {
    public static void main(String[] args) {
        MaxHeap<Integer> heap = new MaxHeap<>();

        // Insert elements
        heap.insert(10);
        heap.insert(40);
        heap.insert(30);
        heap.insert(50);
        heap.insert(20);

        // Find max
        // System.out.println("Max Element: " + heap.()); // Output: 50

        // Get elements greater than 25
        System.out.println("Elements greater than 25: " + heap.getElementsGreaterThan(25)); // Output: [50, 40, 30]

        // Delete max
        System.out.println("Deleted Max: " + heap.delete()); // Output: 50
        // System.out.println("New Max Element: " + heap.()); // Output: 40
    }
}

