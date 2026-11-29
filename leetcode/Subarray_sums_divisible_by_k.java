//974.

//Solution 1 HashMap + PrefixSum
class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map =new HashMap<>();
        map.put(0,1);
        int count=0;
        int sum=0;
        for(int i:nums){
            sum+=i;
            int r=sum%k;
            if(r<0){
                r+=k;
            }
            if(map.containsKey(r)){
                count+=map.get(r);
            }
            map.put(r,map.getOrDefault(r,0)+1);
        }
        return count;
    }
}

//Solution 2 Array + Prefixsum similar to soln 1 but just uses array of size k instead of hashmap because there exist only k possible remainders
// and this array stores it frequencies

 class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int [] arr =new int[k];
        arr[0]=1;
        int count=0;
        int sum=0;
        for(int i:nums){
            sum+=i;
            int r=sum%k;
            if(r<0){
                r+=k;
            }
            count+=arr[r];
            arr[r]++;
        }
        return count;
    }
}
