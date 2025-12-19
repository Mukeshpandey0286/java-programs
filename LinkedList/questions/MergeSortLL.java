package LinkedList.questions;

import LinkedList.LinkedListImplementaion.SinglyLinkedList.LinkedList;
import LinkedList.LinkedListImplementaion.SinglyLinkedList.LinkedList.Node;

public class MergeSortLL {

    public static void main(String[] args) {
        LinkedList f = new LinkedList();
        f.insertAtLast(1);
        f.insertAtLast(3);
        f.insertAtLast(5);
        f.insertAtLast(2);
        f.insertAtLast(4);

        // f.display();
        LinkedList sortedList = sortList(f);
        sortedList.display();
    }

    // Method to sort the linked list
    public static LinkedList sortList(LinkedList list) {
        if (list == null || list.head == null || list.head.next == null) {
            return list;
        }

        Node mid = getMid(list);
        LinkedList leftList = new LinkedList();
        leftList.head = list.head; 
        LinkedList rightList = new LinkedList();
        rightList.head = mid.next; 
        mid.next = null; 

        LinkedList left = sortList(leftList);
        LinkedList right = sortList(rightList);

        return mergeLinkedLists(left, right);
    }

    // Method to merge two sorted linked lists
    public static LinkedList mergeLinkedLists(LinkedList first, LinkedList second) {
        Node f = first.head;
        Node s = second.head;
        LinkedList result = new LinkedList();

        while (f != null && s != null) {
            if (f.value < s.value) {
                result.insertAtLast(f.value);
                f = f.next;
            } else {
                result.insertAtLast(s.value);
                s = s.next;
            }
        }

        while (f != null) {
            result.insertAtLast(f.value);
            f = f.next;
        }

        while (s != null) {
            result.insertAtLast(s.value);
            s = s.next;
        }

        return result;
    }

    // Method to get the middle of the linked list
    public static Node getMid(LinkedList ll) {
        Node fast = ll.head;
        Node slow = ll.head;
        Node prev = null;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            prev = slow;
            slow = slow.next;
        }

        return prev; 
    }
}
