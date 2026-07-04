package DSA.ByteByteGo;

public class ListNode<T> {
    T val;          // value stored in the node
    ListNode<T> next;    // pointer to the next node

    ListNode(T val) {
        this.val = val;
        this.next = null;
    }
}
