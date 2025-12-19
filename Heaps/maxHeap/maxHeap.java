package Heaps.maxHeap;

public class maxHeap {
    int arr[] = new int[100];
    int size;

    maxHeap() {
        arr[0] = -1;
        size = 0;
    }

    // for insertion :- first we have to add the value in the last + 1 position
    // then :- we have to compare that value with the parent node if larger then
    // swap until ind > 1
    // it takes in insertion O(log n) time complexity
    void insert(int val) {
        size = size + 1;
        int ind = size;

        arr[ind] = val;

        while (ind > 1) {
            int parent = ind / 2;
            if (arr[parent] < arr[ind]) {
                swap(arr, parent, ind);
                ind = parent;
            } else
                return;
        }
    }

    // in deletion we always want to delete the root element means the first
    // element.....

    // for deletion :- we have to put the last ind value with the first index mean 1
    // ind
    // then :- remove last node or index value
    // first ind value to its correct position..
    void deletion() {
        if (size == 0) {
            System.out.println("max heap is empty!");
            return;
        }
        arr[1] = arr[size];
        size = size - 1;

        int i = 1;
        while (i < size) {
            int leftChild = 2 * i;
            int rightChild = 2 * i + 1;

            if (leftChild < size && arr[i] < arr[leftChild]) {
                swap(arr, i, leftChild);
                i = leftChild;
            } else if (rightChild < size && arr[i] < arr[rightChild]) {
                swap(arr, i, rightChild);
                i = rightChild;
            } else {
                return;
            }
        }
    }

    void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2 * i;
        int right = 2 * i + 1;

        if (left <= n && arr[largest] < arr[left]) {
            largest = left;
        }

        if (right <= n && arr[largest] < arr[right]) {
            largest = right;
        }

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest);
        }
    }

    void heapSort(int arr[], int n) {
        int size = n;

        while (size > 1) {
            swap(arr, 1, size);
            size--;

            heapify(arr, size, 1);
        }
    }

    void print() {
        for (int i = 1; i <= size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    void swap(int arr[], int s, int e) {
        int temp = arr[s];
        arr[s] = arr[e];
        arr[e] = temp;
    }
}
