package LinkedList.LinkedListImplementaion.CircularLinkedList;

public class CircularLL {

    private Node head;
    private Node tail;
    private int size;

    public CircularLL(){
        this.head = null;
        this.tail = null;
    }

    public void insert(int val){
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            tail = newNode;
            size++;
            return;
        }

        tail.next = newNode;
        newNode.next = head;
        tail = newNode;
        size++;
    }

    public void deleteFirst(){
        if (head == null) {
            System.out.println("Circular linked list is empty!!");
            return;
        }
        if (head.next == null) {
            head = null;
            tail = null;
        }
        Node node = head.next;

        head = node;
        tail.next = head;
        size--;

    }

    public void display(){
        Node node = head;

        if (head != null) {
            do{
                System.out.print(node.val + " -> ");
                node = node.next;
            }while(node != head);
        }
    }

    private class Node {
        int val;
        Node next;
        public Node(int val){
            this.val = val;
        }
    }
}
