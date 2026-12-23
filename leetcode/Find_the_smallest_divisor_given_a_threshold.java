//1283.
//Same as 875.
class Solution {
    static boolean checkFn(int [] arr,int k,int divisor){
        long sum=0;
        for(int i:arr){
            sum+=i/divisor;
            if(i%divisor!=0){
                sum++;
            }
            if(sum>k){
                return false;
            }
        }
        return true;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = 0;
        for (int i:nums){
            if(i>high){
                high=i;
            }
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            System.out.println(mid);
            if(checkFn(nums,threshold,mid)){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}
