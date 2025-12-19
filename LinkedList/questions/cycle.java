package LinkedList.questions;

import LinkedList.LinkedListImplementaion.SinglyLinkedList.LinkedList;
import LinkedList.LinkedListImplementaion.SinglyLinkedList.LinkedList.Node;

public class cycle {
    public static void main(String[] args) {
        // Create a LinkedList and add nodes manually
        LinkedList ll = new LinkedList();
        ll.head = new Node(10);
        ll.head.next = new Node(20);
        ll.head.next.next = new Node(30);
        ll.head.next.next.next = new Node(40);
        ll.head.next.next.next.next = new Node(50);
        ll.head.next.next.next.next.next = new Node(60);

        // Creating a cycle: making the last node point to one of the earlier nodes
        ll.head.next.next.next.next.next = ll.head; // 60 -> 10 (cycle)

        System.out.println(isCycle(ll));
        System.out.println(cycleLength(ll));
    }

    public static boolean isCycle(LinkedList ll){
        Node fast = ll.head;
        Node slow = ll.head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                // System.out.println(fast.value + "slow " + slow.value);
                return true;
            }
        }
        return false;
    }

    public static int cycleLength(LinkedList ll){
        Node fast = ll.head;
        Node slow = ll.head;

        int s =0, e=0;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            s++;
            e++;
            if (fast == slow) {
                return calculateCycleLength(slow);
            }
        }
        return -1;
    }
    private static int calculateCycleLength(Node slow) {
        Node current = slow;
        int length = 0;
    
        // Move through the cycle until we meet the slow pointer again
        do {
            current = current.next;
            length++;
        } while (current != slow);
    
        return length;
    }
}
