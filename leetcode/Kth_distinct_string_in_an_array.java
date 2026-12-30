//2053.
class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String i :arr){
            if(map.get(i)==1){
                if(k==1){
                    return i;
                }
                k--;
            }
        }
        return "";
    }
}
