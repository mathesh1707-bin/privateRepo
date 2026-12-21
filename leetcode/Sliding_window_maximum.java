//239.
// Brute-force kinda logic 2597ms
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int max=Integer.MIN_VALUE;
        int n=nums.length;
        int life=0;
        int [] ans=new int[n-k+1];
        for(int i=0;i<k;i++){
            if(nums[i]>max){
                life=i;
                max=nums[i];
            }
        }
        ans[0]=max;
        for(int i=k;i<n;i++){
            if(life<i-k+1){
                max=Integer.MIN_VALUE;
                for(int j=i-k+1;j<=i;j++){
                    if(nums[j]>max){
                        life=j;
                        max=nums[j];
                    }
                }
                ans[i-k+1]=max;
            }
            else{
                if(max<nums[i]){
                    max=nums[i];
                    life=i;
                }
                ans[i-k+1]=max;
                
            }
        }
        return ans;
    }
}

//Approach 2 : Usage of Deque and maintain the max of a window at the First of the queue 30ms
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq=new ArrayDeque<>();
        int n=nums.length;
        int [] ans=new int[n-k+1];

        for(int i=0;i<n;i++){
          // check if current top is valid for the window
            while(!dq.isEmpty() && dq.peekFirst()<i-k+1){
                dq.pollFirst();
            }
          // pop if element at last is less than the newly encountered element
            while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
          //if window size reaches start storing max values of each windows
            if(i>=k-1){
                ans[i-k+1]=nums[dq.peekFirst()];
            }
        }
        return ans;
    }
}
