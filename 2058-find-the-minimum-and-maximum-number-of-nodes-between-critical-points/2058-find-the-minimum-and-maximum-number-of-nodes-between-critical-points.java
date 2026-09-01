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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
        int i = 1;
        ListNode prev = head;
        head=head.next;
        ListNode temp = head.next;
        while(head!=null && head.next!=null ){
            if(prev.val<head.val && temp.val<head.val){
                arr.add(i);
            }
            if(prev.val>head.val && temp.val>head.val){
                arr.add(i);
            }
            i++;
            prev = head;
            head = head.next;
            temp = head.next;
        }
        int a[] = {-1,-1};
        int n = arr.size();
        if(n<2){
            return a;
        }
        a[1] = arr.get(n-1) - arr.get(0);
        int min = Integer.MAX_VALUE;
        for(int j=1;j<n;j++){
            min = Math.min(min,arr.get(j) - arr.get(j-1));
        }
        a[0] = min;
        return a;
    }
}