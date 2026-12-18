//25.
//Approach 
//reverse group wise and return newHead newTail and nextHead
//and appropriately assign those linked list states to form a sequence


class Solution {
    static ListNode[] reverse(ListNode head,int k){
        ListNode current=head;
        ListNode prev=null;

        for(int i=0;i<k;i++){
            if(current!=null){
                ListNode next=current.next;
                current.next=prev;
                prev=current;
                current=next;
            }
        }

        return new ListNode[] {prev,head,current};
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        int count=0;
        ListNode countSake=head;
        while(countSake!=null){
            count++;
            countSake=countSake.next;
        }

        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode prevTail=dummy;
        ListNode current=head;

        for(int i=(count/k);i>0;i--){
            ListNode[] res=reverse(current,k);
            ListNode newHead=res[0];
            ListNode newTail=res[1];
            ListNode nextHead=res[2];

            prevTail.next=newHead;
            newTail.next=nextHead;
            prevTail=newTail;
            current=nextHead;
        }
        return dummy.next;
    }
}
