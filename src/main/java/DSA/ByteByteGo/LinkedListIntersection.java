package DSA.ByteByteGo;

public class LinkedListIntersection {
    static void printListNode(ListNode<Integer> head){
        ListNode<Integer> current = head;
        while(current != null){
            System.out.print(current.val + " --> " );
            current = current.next;
        }
    }
    static void main(String[] args) {
        ListNode<Integer> common = new ListNode(8);
        common.next= new ListNode(7);
        common.next.next = new ListNode(2);

        ListNode<Integer> listA = new ListNode(1);
        listA.next = new ListNode(3);
        listA.next.next = new ListNode(4);
        listA.next.next.next = common; // attach common tail

        ListNode<Integer> listB = new ListNode(6);
        listB.next = new ListNode(4);
        listA.next.next = common; // attach common tail

        printListNode(listA);
        printListNode(listB);

        ListNode<Integer> result =  intesectionList(listA, listB);
        //print list node

        System.out.print(" LinkedList: ");
        //print after reverse linkedlist Node
        printListNode(result);

    }

    static ListNode<Integer> intesectionList(ListNode<Integer> listA, ListNode<Integer> listB){

        for(ListNode<Integer> a = listA; a != null; a = a.next){
            for(ListNode<Integer> b = listB; b != null; b = b.next){
                if(a.val.equals(b.val)){
                    return a;
                }
            }
        }
        return null;
    }
}
