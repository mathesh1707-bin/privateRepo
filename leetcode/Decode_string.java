//394.
//Attempt 1:
class Solution {
    public String decodeString(String s) {
        Stack<Character> st=new Stack<>();
        Stack<Integer> count=new Stack<>();
        for(char c:s.toCharArray()){
            if(c==']'){
                StringBuilder temp=new StringBuilder();
                StringBuilder t=new StringBuilder();
                StringBuilder res=new StringBuilder();
                while(st.peek()!='['){
                    temp.append(st.pop());
                }
                st.pop();
                while(!st.isEmpty() && Character.isDigit(st.peek())){
                    t.append(st.pop());
                }
                
                int times=Integer.valueOf(t.reverse().toString());
                
                for(int i=0;i<times;i++){
                    res.append(temp);
                }
                res.reverse();
                String str=res.toString();
                // System.out.println(str);
                
                for(char ch:str.toCharArray()){
                    st.push(ch);
                }
            }
            else{
                st.push(c);
            }
        }
        StringBuilder finalResult=new StringBuilder();
        while(!st.isEmpty()){
            finalResult.append(st.pop());
        }
        return finalResult.reverse().toString();
    }
}
//Attempt 2:
