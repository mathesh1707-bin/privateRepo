//1475.
//Approach 1 : Brute Force 2ms
class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        int [] ans=new int[n];
        for(int i=1;i<n;i++){
            int idx=i;
            while(idx<n && prices[i-1]<prices[idx]){
                idx++;
            }
            if(idx<n){
                ans[i-1]=Math.abs(prices[i-1]-prices[idx]);
            }
            else{
                ans[i-1]=prices[i-1];
            }
        }
        ans[n-1]=prices[n-1];
        return ans;
    }
}

//Approach 2 : Monotonic Stack 5ms
class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        int [] ans=new int[n];
        Stack<Integer> st=new Stack<>();
        
        for(int i=n-1;i>=0;i--){
            ans[i]=prices[i];
            while(!st.isEmpty() && st.peek()>prices[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[i]=Math.abs(prices[i]-st.peek());
            }
            st.push(prices[i]);
        }
        ans[n-1]=prices[n-1];
        return ans;
    }
}
