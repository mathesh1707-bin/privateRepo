//21.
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        Queue<Integer> q=new PriorityQueue<>();
        ListNode cur=list1;
        while(cur!=null){
            q.offer(cur.val);
            cur=cur.next;
        }
        ListNode ren=list2;
        while(ren!=null){
            q.offer(ren.val);
            ren=ren.next;
        }
        if(q.isEmpty()){
            return null;
        }
        //insert the sorted vlaues into the linked list
        ListNode head=new ListNode(-1);
        ListNode tail=head;

       while(!q.isEmpty()){
            tail.next=new ListNode(q.poll());
            tail=tail.next;
        }
        return head.next;
        
    }
}
