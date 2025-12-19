package LinkedList.LinkedListImplementaion.CircularLinkedList;

public class main {
    public static void main(String[] args) {
        CircularLL ll = new CircularLL();

        ll.insert(0);
        ll.insert(20);
        ll.insert(40);
        ll.insert(60);
        ll.insert(60);
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();
        ll.deleteFirst();

        ll.display();
    }
}
