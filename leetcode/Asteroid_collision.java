//735.

// Positive followed by negative alone will collide 
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i:asteroids){
            if(st.isEmpty() || st.peek()<0){
                st.push(i);
            }
            else{
                if(i>0){
                    st.push(i);
                }
                else{
                    while(!st.isEmpty() && st.peek()>0 && Math.abs(i)>st.peek()){
                        st.pop();
                    }
                    if (!st.isEmpty() && st.peek()>0) {
                        if(st.peek()==Math.abs(i)){
                            st.pop();
                        }
                        continue;
                    }
                    st.push(i);
                }
            }
        }
        
        int idx=st.size()-1;
        int [] ans=new int[st.size()];
        while(!st.isEmpty()){
            ans[idx]=st.pop();
            idx--;
        }
        return ans;
    }
}
