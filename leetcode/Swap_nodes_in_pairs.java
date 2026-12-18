//24.

class Solution {
    static ListNode[] reversePart(ListNode head){
        ListNode current=head;
        ListNode prev=null;
        for(int i=0;i<2;i++){
            if(current!=null){
                ListNode next=current.next;
                current.next=prev;
                prev=current;
                current=next;
            }
        }
        return new ListNode[] {prev,head,current};
    }
    public ListNode swapPairs(ListNode head) {
        if(head==null){
            return head;
        }

        int count=0;
        ListNode countSake=head;
        while(countSake!=null){
            count++;
            countSake=countSake.next;
        }

        ListNode dummy=new ListNode(0,head);
        ListNode dummyHead=dummy;
        ListNode current=head;
        for(int i=(count/2);i>0;i--){
            ListNode []res=reversePart(current);
            ListNode newHead=res[0];
            ListNode newTail=res[1];
            ListNode nextHead=res[2];

            dummyHead.next=newHead;
            newTail.next=nextHead;
            dummyHead=newTail;
            current=nextHead;
        }
        return dummy.next;
    }
}
