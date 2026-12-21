/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode left = dummy, right = head;
        while(n > 0)
        {
            right = right.next;
          //  System.out.println("dummy1=="+ dummy.next.val);
            n--;
        }
        while(right != null)
        {
            left = left.next;
            right = right.next;
        }
      //  System.out.println("dummy2=="+ dummy.next.val);
        left.next = left.next.next;
        //System.out.print("dummy3=="+ dummy.val);
        return dummy.next;
    }
}
