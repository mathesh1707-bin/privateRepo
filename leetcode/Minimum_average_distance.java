class Solution {
    public int minimumAverageDifference(int[] nums) {
        long [] prefix=new long[nums.length]; 
        long [] suffix=new long[nums.length]; 
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        suffix[nums.length-1]=nums[nums.length-1];
        for(int i=nums.length-2;i>=0;i--){
            suffix[i]=suffix[i+1]+nums[i];
        }
        int res=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            long x = prefix[i] / (i+1);
            long y = 0;
            if(i != nums.length-1){
                y = suffix[i+1] / (nums.length-i-1);
            }
            long diff=Math.abs(x-y);
            if(diff<min){
                min=(int)diff;
                res=i;
            }
        }
        return res;
    }
}
