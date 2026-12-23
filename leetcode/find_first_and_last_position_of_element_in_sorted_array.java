//34.
//Attemp1 : Normal linear search approach
class Solution {
    public int[] searchRange(int[] arr, int target) {
        int st = -1;
        int lt = -1;
        int[] res = new int[2];

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != target) {
                continue;
            }

            if (st == -1) {
                st = i;
            }

            lt = i;
        }

        res[0] = st;
        res[1] = lt;

        return res;
    }
}
//Attempt 2 : Binary Search 
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int low=0;
        int high=n-1;

        int lb=n;
        int ub=n;
        while(low<=high){
            int mid=low+(high-low)/2;

            if(nums[mid]>=target){
                lb=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        if(lb==n ||nums[lb]!=target){
            return new int[]{-1,-1};
        }
        low=0;
        high=n-1;
        while(low<=high){
            int mid=low+(high-low)/2;

            if(nums[mid]>target){
                ub=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return new int[]{lb,ub-1};

    }
}
