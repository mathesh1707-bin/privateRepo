//875.
//Same as 153. refer it and just change some condition be proud you solved it yourself
class Solution {
    static boolean checkFn(int[] piles,int h,int rate){
        long count=0;
        for(int i:piles){
            count+=(i/rate);
            if(i%rate!=0){
                count++;
            }
            if(count>h){
                return false;
            }
        }
        return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int low=1;
        int high=0;
        for(int i:piles){
            if(i>high){
                high=i;
            }
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(checkFn(piles,h,mid)){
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
