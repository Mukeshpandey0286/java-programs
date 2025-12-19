package LinkedList.LinkedListImplementaion.DoublyLinkedList;

public class main {
    public static void main(String[] args) {
        
        doublyLL list = new doublyLL();

        list.insertFirst(3);
        list.insertFirst(4);
        list.insertFirst(5);
        list.insertAtLast(0);
        list.insertAtLast(10);
        list.insertAtPos(100, 1);
        // list.deleteFirst();
        // list.deleteAtLast();
        list.deleteAtPos(0);
        list.display();
        list.lenght();
        list.displayReverse();
    }
}
