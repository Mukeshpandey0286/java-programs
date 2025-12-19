package Heaps.maxHeap;

public class main {
    public static void main(String[] args) {
        maxHeap mh = new maxHeap();
        mh.insert(55);
        mh.insert(52);
        mh.insert(53);
        mh.insert(54);
        mh.insert(56);

        mh.print();
        mh.deletion();
        mh.print();

        // we convert an array to the maxheap ...
        int arr[] = { -1, 54, 53, 55, 52, 50 };

        for (int i = 5 / 2; i > 0; i--)
            mh.heapify(arr, 5, i);

        System.out.println("printing heapify elements :- ");
        for (int i = 1; i <= 5; i++)
            System.out.print(arr[i] + " ");
        System.out.println();

        // sorting the heap
        mh.heapSort(arr, 5);

        System.out.println("printing heap sort elements :- ");
        for (int i = 1; i <= 5; i++)
            System.out.print(arr[i] + " ");
    }
}
