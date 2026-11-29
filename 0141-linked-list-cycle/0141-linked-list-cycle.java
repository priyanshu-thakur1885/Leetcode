/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) 
    {
        if(head==null)
            return false;
        ListNode big=head;
        ListNode baby=head;
        while(big.next!=null && big.next.next!=null)
        {
            baby=baby.next;
            big=big.next.next;
            if(baby==big)
                return true;
        }
    return false;
    }
}