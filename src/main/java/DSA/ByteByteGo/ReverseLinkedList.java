package DSA.ByteByteGo;

public class ReverseLinkedList {
    static void printListNode(ListNode<Integer> head){
        ListNode<Integer> current = head;
        while(current != null){
            System.out.print(current.val + " --> " );
            current = current.next;
        }
    }
    static void main(String[] args) {
        ListNode<Integer> head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(4);
        head.next.next.next = new ListNode(7);
        head.next.next.next.next = new ListNode(3);
        //print list node
        printListNode(head);
        System.out.print("Reverse LinkedList: ");
        //print after reverse linkedlist Node
      //  printListNode(reverseLinkedList(head));

       // removeKthLastNodeFromLinkedList(head, 2);
        removeNodeByValue(head,2);
        printListNode(head);
    }

    static ListNode<Integer> reverseLinkedList(ListNode<Integer> head) {
        ListNode<Integer> curr = head;
        ListNode<Integer> prev = null;
        while(curr != null){
            ListNode<Integer> next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    static ListNode<Integer> removeKthLastNodeFromLinkedList(ListNode<Integer> head, int k){
        // create dummy list
        ListNode<Integer> dummyList = new ListNode(-1);
        dummyList.next = head;
        ListNode<Integer> trailer = dummyList;
        ListNode<Integer> leader = dummyList;
        for (int i = 0; i < k; i++) {
            leader = leader.next;

            if(leader == null){
                return head;
            }
        }
        while(leader.next != null){
            trailer = trailer.next;
            leader = leader.next;

        }
        trailer.next = trailer.next.next;
        return dummyList.next;
    }

    static ListNode<Integer> removeNodeByValue(ListNode<Integer> head, int value){
        ListNode<Integer>  dummy = new ListNode<>(-1);
        dummy.next = head;

        ListNode<Integer>  current = dummy;
        if(current == null){
            return current;
        }
        // traverse until we find node before the target value
        while(current.next != null){
                if(current.next.val == value){ // this check will valide the node value
                    current.next = current.next.next;
                    break; // remove that value only
                }
                current = current.next;
        }
    return  dummy.next;  // return new head;

    }
}
