//930.
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer,Integer> map =new HashMap<>();
        int count=0;
        int sum=0;
        map.put(0,1);
        for(int i:nums){
            sum+=i;
            int needed=sum-goal;
            if(map.containsKey(needed)){
                count+=map.get(needed);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
}

