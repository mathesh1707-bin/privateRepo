//316.
// a doubt with GPT So suppose actually a given string consists of four unique characters. Three of them have already been displayed, I mean added to the STR. And when I encounter the new, the last remaining element, I could just append it and stop. But instead of doing that, I'm going to pop it all till the next smaller element is being attained. And after the, that point, there don't even exist other values. That is the popped values. So I can't generate the correct answer. For example, the example C B A C B C B C, this example could be a best because the output will get A B C. But between the A C D, the C and D are getting popped by B
// that is why u use freq array
class Solution {
    public String removeDuplicateLetters(String s) {
        boolean [] visited=new boolean [26];
        int [] freq = new int [26];
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            freq[c-'a']--;
            if(visited[c-'a']){
                continue;
            }
            while(!str.isEmpty() && c<str.charAt(str.length()-1) && freq[str.charAt(str.length()-1)-'a']>0){
                visited[str.charAt(str.length()-1)-'a']=false;
                str.deleteCharAt(str.length()-1);
            }
            str.append(c);
            visited[c-'a']=true;
        }
        return str.toString();
    }
}
