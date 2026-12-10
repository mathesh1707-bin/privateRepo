//2295.
class Solution {
    public int[] arrayChange(int[] nums, int[][] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i][0])){
                int x=map.get(arr[i][0]);
                map.put(arr[i][1],x);
                nums[x]=arr[i][1];
                
            }
        }
        return nums;
    }
}
