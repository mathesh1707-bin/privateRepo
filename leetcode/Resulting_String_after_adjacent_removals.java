//3561.
//imitating the stack workflow using stringbuilder 

class Solution {
    public String resultingString(String s) {
        StringBuilder str=new StringBuilder();
        for(char c:s.toCharArray()){
            if(str.length()>0){
                char t=str.charAt(str.length()-1);
                int diff=Math.abs(t-c);
                if(diff==1 || diff==25){
                    str.deleteCharAt(str.length()-1);
                    continue;
                }
            }
            str.append(c);
        }
        return str.toString();
    }
}
