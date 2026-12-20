//503.
//Approach 1: 0->n
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int [] ans=new int[n];
        Arrays.fill(ans,-1);

        for(int i=0;i<n*2;i++){
            int curr=i%n;
            while(!st.isEmpty() && nums[st.peek()]<nums[curr]){
                ans[st.pop()]=nums[curr];
            }
            st.push(curr);
        }
        return ans;
    }
}

//Approach 2: n->0
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int [] ans=new int[n];
        Arrays.fill(ans,-1);

        for(int i=n*2-1;i>=0;i--){
            int curr=i%n;
            while(!st.isEmpty() && st.peek()<=nums[curr]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[curr]=st.peek();
            }
            st.push(nums[curr]);
        }
        return ans;
    }
}
