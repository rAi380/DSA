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
    public boolean isPalindrome(ListNode head) {
        // ListNode slow = head;
        // ListNode fast = head;
        // while(fast!=null && fast.next!=null){
        //     slow = slow.next;
        //     fast = fast.next.next;
        // }
        // ListNode left = head;
        // ListNode right = reverse(slow);
        // while(right!=null){
        //     if(left.val != right.val){
        //         return false;
        //     }
        //     left = left.next;
        //     right = right.next;
        // }
        // return true;
        // ListNode slow = head;
        // ListNode fast = head;
        // while(fast!=null && fast.next!=null){
        //     slow=slow.next;
        //     fast = fast.next.next;
        // }
        // ListNode temp = slow;
        // ListNode prev = null;
        // while(temp!=null){
        //     ListNode curr = temp.next;
        //     temp.next = prev;
        //     prev = temp;
        //     temp = curr;
        // }
        // ListNode right = prev;
        // ListNode left = head;
        // if(head==null || head.next==null){
        //     return true;
        // }
        // while(left!=slow){
        //     if(left.val!=right.val){
        //         return false;
        //     }
        //     left = left.next;
        //     right = right.next;
        // }
        // return true;
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode prev = null;
        ListNode temp = slow;
        while(temp!=null){
            ListNode curr = temp.next;
            temp.next = prev;
            prev = temp;
            temp = curr;
        }
        ListNode left = head;
        ListNode right = prev;
        while(right!=null){
            if(left.val!=right.val){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    // public static ListNode reverse(ListNode head){
    //     ListNode temp = head;
    //     ListNode prev = null;
    //     while(temp!=null){
    //         ListNode curr = temp.next;
    //         temp.next = prev;
    //         prev = temp;
    //         temp = curr;
    //     }
    //     return prev;
    // }
}