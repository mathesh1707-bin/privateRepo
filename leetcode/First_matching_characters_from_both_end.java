//3884.

//Approach 1 : 2 pointer 1ms
class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int j=s.length()-1;
        boolean found=false;
        while(i<j){
            if(s.charAt(i)==s.charAt(j)){
                found=true;
                break;
            }
            i++;
            j--;
        }
        if(s.length()%2==0 && !found){
            return -1;
        }
        return i;
    }
}

//Approach 2 : 
class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                return i;
            }
        }
        return -1;
    }
}
