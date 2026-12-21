//394.

class Solution {
    public String decodeString(String s) {
        Stack<StringBuilder> strings=new Stack<>();
        Stack<Integer> counts=new Stack<>();
        StringBuilder curr=new StringBuilder();
        int num=0;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                num=num*10+(c-'0');
            }
            else if(c=='['){
                strings.push(curr);
                counts.push(num);
                curr=new StringBuilder();
                num=0;
            }
            else if(c==']'){
                int times=counts.pop();
                StringBuilder content=strings.pop();
                for(int i=0;i<times;i++){
                    content.append(curr);
                }
                curr=content;
            }
            else{
                curr.append(c);
            }
        }
        return curr.toString();
    }
}
