package LinkedList.LinkedListImplementaion.DoublyLinkedList;

public class doublyLL {
    Node head;
    int size;

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if (head != null) {
            head.prev = node;
        }
        head = node;
        size++;
    }

    public void insertAtLast(int val){
      
        if (size == 0 && head == null) {
            insertFirst(val);
            return;
        }
        Node last = head;

        while (last.next != null) {
            
            last = last.next;
        }
        Node temp = new Node(val);
        last.next = temp;
        temp.prev = last;
        temp.next = null;

        size++;
    }

    public void insertAtPos(int val, int pos){
        if (size < pos) {
            System.out.println("Invalid position!!");
            return;
        }

        if (pos == 0) {
            insertFirst(val);
            return;
        }
        if (pos == size) {
            insertAtLast(val);
            return;
        }
        Node currNode = getPos(pos-1);

        Node temp = new Node(val);
        Node nexNode = getPos(pos);

        currNode.next = temp;
        temp.prev = currNode;
        temp.next = nexNode;
        nexNode.prev = temp;
size++;
    }

    public void deleteFirst(){
        if (head == null) {
            System.out.println("Linked List is already empty!!");
            return;
        }
        if (head.next == null) {
            head = null;
            System.out.println("null");
            return;
        }

        Node temp = head.next;
        head= null;
        head = temp;
        head.prev = null;
size--;
    }

    public void deleteAtLast(){
        Node lastNode = head;
        if (head == null) {
            System.out.println("Linked List is already empty!!");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        while (lastNode.next.next != null) {
            lastNode = lastNode.next;
        }

        lastNode.next = null;
        size--;
        
    }

    public void deleteAtPos(int pos) {
        if (pos < 0 || pos >= size || head == null) {
            System.out.println("Position out of bounds!!");
            return;
        }
    
        if (pos == 0) {
            deleteFirst();
            return;
        }
    
        if (pos == size - 1) {
            deleteAtLast();
            return;
        }
    
        Node posNode = getPos(pos);
        Node prePosNode = posNode.prev;
        Node nextPosNode = posNode.next; 
    
        if (prePosNode != null) {
            prePosNode.next = nextPosNode;
        }
    
        if (nextPosNode != null) {
            nextPosNode.prev = prePosNode;
        }
    
        posNode.next = null; 
        posNode.prev = null; 
    
        size--;
    }
    
    public void lenght(){
        System.out.println("Linked list size is :- " + size);
    }

    public Node getPos(int pos){
        Node ans = head;
        for(int i=0; i<pos; i++){
            ans = ans.next;
        }
        return ans;
    }

    public void display(){
        if (head == null) {
            System.out.println("Empty Linked List!! Nothing to show");
            return;
        }
        Node node = head;
        while (node != null) {
           System.out.print(node.val + " -> ");
           node = node.next;
        }
        System.out.println("END");
    }

    public void displayReverse(){
        if (head == null) {
            System.out.println("Empty Linked List!!");
            return;
        }
        Node node = head;
        Node last = null;

        while (node != null) {
            last = node;
            node = node.next;
        }
        while (last != null) {
            System.out.print(last.val + " -> ");
            last = last.prev;
        }
        System.out.println("START");
    }




    // this is node struct-->

    private class Node {
        int val;
        Node next;
        Node prev;

        public Node(int val){
            this.val = val;
        }

        public Node(int val, Node next, Node prev){
            this.val = val;
            this.next = next;
            this.prev = prev;
        }

    }
}
