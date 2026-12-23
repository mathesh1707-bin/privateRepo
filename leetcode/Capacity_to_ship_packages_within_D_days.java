//1011.
//Same as 875.
class Solution {
    static boolean checkFn(int[]arr,int days,int rate){
        int i=0;
        while(i<arr.length){
            int x=i;
            int sum=0;
            while(i<arr.length && sum+arr[i]<=rate){
                sum+=arr[i];
                i++;
            }
            days--;
            if(days<0){
                return false;
            }
        }
        return true;
    }
    public int shipWithinDays(int[] arr, int days) {
        int low=0;
        int high=0;
        for(int i:arr){
            if(i>low){
                low=i;
            }
            high+=i;
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(checkFn(arr,days,mid)){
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
