//141.
    //my approach 6ms
    public class Solution {
        public boolean hasCycle(ListNode head) {
            HashMap<ListNode,Boolean> map=new HashMap<>();
            ListNode current=head;
            while(current!=null){
                if(map.containsKey(current)){
                    return true;
                }
                map.put(current,true);
                current=current.next;
            }
            return false;
        }
    }

// slow fast approach 0ms

public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast=head,slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow){
                return true;
            }
        }
        return false;
    }
}
