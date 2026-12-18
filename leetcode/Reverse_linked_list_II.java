//92.

class Solution {
    static ListNode reversePart(ListNode beforeLeft,ListNode afterRight){
        ListNode current=beforeLeft.next;
        ListNode prev=null;

        while(current!=afterRight){
            ListNode next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        return prev;
    }
    public ListNode reverseBetween(ListNode head, int left,int right) {
        if(head==null || left==right){
            return head;
        }
        int count=0;
        ListNode countSake=head;
        while(countSake!=null){
            count++;
            countSake=countSake.next;
        }

        ListNode dummy=new ListNode(0,head);
        ListNode beforeLeft=dummy;
        ListNode atRight=dummy;
        for(int i=1;i<left;i++){
            beforeLeft=beforeLeft.next;
        }
        for(int i=1;i<=right;i++){
            atRight=atRight.next;
        }
        ListNode newTail=beforeLeft.next;
        ListNode afterRight=atRight.next;
        ListNode newHead=reversePart(beforeLeft,afterRight);

        beforeLeft.next=newHead;
        newTail.next=afterRight;
        return dummy.next;
    }
}
