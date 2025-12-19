package LinkedList.questions;

import LinkedList.LinkedListImplementaion.SinglyLinkedList.LinkedList;
import LinkedList.LinkedListImplementaion.SinglyLinkedList.LinkedList.Node;

public class mergeSortedLL {
   public static void main(String[] args) {
    LinkedList f = new LinkedList();
    LinkedList s = new LinkedList();

    f.insertAtLast(1);
    f.insertAtLast(3);
    f.insertAtLast(5);

    s.insertAtLast(1);
    s.insertAtLast(2);
    s.insertAtLast(5);
    s.insertAtLast(9);
    
    LinkedList ans = mergLinkedList(f, s);
    ans.display();
   } 

   public static LinkedList mergLinkedList(LinkedList first, LinkedList second){
    Node f = first.head;
    Node s = second.head;
    LinkedList ans = new LinkedList();

    while (f != null && s != null) {
        if (f.value < s.value) {
            ans.insertAtLast(f.value);
            f = f.next;
        }else{
            ans.insertAtLast(s.value);
            s = s.next;
        }
    }

    while (f != null) {
        ans.insertAtLast(f.value);
        f = f.next;
    }

    while (s != null) {
        ans.insertAtLast(s.value);
        s = s.next;
    }

    return ans;
   }
}
