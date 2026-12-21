//61.
// Approach instead of shifting k times calculate the pos of tail it will have after the last shift i.e len-k-1 is the last newTail hence tail.next will be the newHead
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null){
            return head;
        }
        int len=0;
        ListNode tail=head;
        while(tail.next!=null){
            tail=tail.next;
            len++;
        }
        len++;
        int cycleCount=k%len;
        int shiftCount=len-k-1;
        if(cycleCount==0){
            return head;
        }
        tail.next=head;
        ListNode newTail=head;
        for(int i=0;i<shiftCount;i++){
            newTail=newTail.next;
        }
        ListNode newHead=newTail.next;
        newTail.next=null;
        return newHead;
    }
}
