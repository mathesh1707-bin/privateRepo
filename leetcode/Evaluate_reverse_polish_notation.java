//150.
//Casual problem make sure to check the notes for a tip :)
class Solution {
    public int evalRPN(String[] tokens) {
        int result=0;
        Stack<Integer> st=new Stack<>();
        for(String s:tokens){
            if(s.equals("+")){
                int n2=st.pop();
                int n1=st.pop();
                int ans=n1+n2;
                st.push(ans);
            }
            else if(s.equals("-")){
                int n2=st.pop();
                int n1=st.pop();
                int ans=n1-n2;
                st.push(ans);
            }
            else if(s.equals("*")){
                int n2=st.pop();
                int n1=st.pop();
                int ans=n1*n2;
                st.push(ans);
            }
            else if(s.equals("/")){
                int n2=st.pop();
                int n1=st.pop();
                int ans=n1/n2;
                st.push(ans);
            }
            else{
                st.push(Integer.valueOf(s));
            }
        }
        return st.peek();
    }
}
