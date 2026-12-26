//3842.
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] freq=new int[101];
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i:bulbs){
            freq[i]++;
        }

        for(int i=0;i<101;i++){
            if(freq[i]%2!=0){
                ans.add(i);
            }
        }
        
        Collections.sort(ans);
        return ans;
    }
}
