//402.
//Approach : maintain a increasing monotonic stack
class Solution {
    public String removeKdigits(String num, int k) {
        int n=num.length();
        if(n==k){
            return "0";
        }
        StringBuilder str=new StringBuilder();
        for(int i=0;i<n;i++){
            char c=num.charAt(i);
            while(!str.isEmpty() && k>0 && c<str.charAt(str.length()-1)){
                str.deleteCharAt(str.length()-1);
                k--;
            }
            str.append(c);
        }
        while(k>0){
            if(!str.isEmpty()){
                str.deleteCharAt(str.length()-1);
            }
            k--;
        }

        while(str.length()>1){
            if(str.charAt(0)=='0'){
                str.deleteCharAt(0);
            }
            else{
                break;
            }
        }
        return str.toString();
        
    }
}
