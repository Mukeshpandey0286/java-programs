package LinkedList.LinkedListImplementaion.SinglyLinkedList;

public class LinkedList {
    public Node head;
    private Node tail;
    private int size;

    public LinkedList(){
        this.size = 0;
    }
    public void length(){
        System.out.println("lenght of linked list is :- " +size);
    }

    public static class Node {
        public int value;
        public Node next;

        public Node(int value){
            this.value = value;
        }
        public Node(int value, Node next){
            this.value = value;
            this.next = next;
        }
    }
    public void indsertAtBegin(int v) {
        Node temp = new Node(v);
        temp.next = head;
        head = temp;

        if (tail == null) {
            tail = head;
        }
        size +=1;
    }

    public void insertAtIndex(int val, int index){
        if (index == 0) {
            indsertAtBegin(val);
            return;
        }
        if (index == size) {
            insertAtLast(val);
            return;
        }

        Node temp = head;

        for(int i=1; i<index; i++){
            temp = temp.next;
        }
        Node node = new Node(val, temp.next);
        temp.next = node;
    }

    public void insertAtLast(int val){
        if (tail == null) {
            indsertAtBegin(val);
            return;
        }
       Node tep = new Node(val);
       tail.next = tep;
       tail = tep;
       size ++;
    }

    public void deleteAtStart(){

        if (head == null) {
            System.out.println("Empty linked list!!");
        }

        if (head.next == null) {
            head = null;
            System.out.println("null");
            return;
        }
        Node heaNode = head.next;
        head = null;
        head = heaNode;

    }

    public void deleteAtLast(){
        if (head == null) {
            System.out.println("Linked List is empty!!");
            return;
        }
        
        if (head.next == null) {
            head = null;
            System.out.println("null");
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        tail = temp;
        tail.next = null;
        size--;

    }

    public void deleteAtIndex(int index){
        if (index > size) {
            System.out.println("Index out of bound!!");
            return;
        }

        if (index ==0) {
            deleteAtStart();
            return;
        }
        if (index == size) {
            deleteAtLast();
            return;
        }

        Node temp= head;
            for(int i=0; i<index-1; i++){
                temp = temp.next;
            }
            Node nextNode = temp.next.next;
        if (nextNode != null) {
        temp.next = nextNode;
            }
            else{
                temp = null;
            }
            size--;
    }

    public Boolean find(int val){
       Node node = head;

       while (node != null) {
        if (node.value == val) {
            return true;
        }else{
            node = node.next;
        }
       }
       return false;
    }

    public void insertRecursion(int val, int index){
        head = insertRecursion(val, index, head);
    }
    
    private Node insertRecursion(int val, int index, Node node){
        if (index == 0) {
            Node temp = new Node(val, node);
            size++;
            return temp;
        }
        
        node.next = insertRecursion(val, --index, node.next);
        return node;
    }

    public void display() {
        // we created new node because when we working with the directly head in this case head will be moved at the null means at the last ;
        Node temp  = head;
        while(temp != null) {
            System.out.print(temp.value + " -> ");
                temp = temp.next;
            }
            System.out.println("END");
    }
    
}
