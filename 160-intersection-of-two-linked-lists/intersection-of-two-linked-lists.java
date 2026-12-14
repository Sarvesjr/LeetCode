public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while(a!=b){
            a = a != null ? a.next : headB; //while a is not null a = a.next, else a = headB
            b = b != null ? b.next : headA; // while b is not null b = b.next, else b = headA
        }
        return a;
    }
}