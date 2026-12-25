//496.

//Approach 1 : Brute-Fore 3ms
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=1;i<nums2.length;i++){
            int x=i;
            while(x<nums2.length-1 && nums2[x]<nums2[i-1]){
                x++;
            }
            if(nums2[x]>nums2[i-1]){
                map.put(nums2[i-1],nums2[x]);
            }
        }
        for(int i=0;i<nums1.length;i++){
            if(map.containsKey(nums1[i])){
                nums1[i]=map.get(nums1[i]);
            }
            else{
                nums1[i]=-1;
            }
        }
        return nums1;
    }
}

//Approach 2 : Replaced HashMap with array of maximum size 1ms 
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int [] res=new int[10001];
        for(int i=1;i<nums2.length;i++){
            res[nums2[i-1]]=-1;
            int x=i;
            while(x<nums2.length-1 && nums2[x]<nums2[i-1]){
                x++;
            }
            if(nums2[x]>nums2[i-1]){
                res[nums2[i-1]]=nums2[x];
            }
        }
            res[nums2[nums2.length-1]]=-1;
        for(int i=0;i<nums1.length;i++){
            nums1[i]=res[nums1[i]];
        }
        return nums1;
    }
}

//Approach 3 : Monotonic Stack 
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums2.length;
        Stack<Integer> st=new Stack<>();
        int [] ans=new int[10001];
        Arrays.fill(ans,-1);
        
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<nums2[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                ans[nums2[i]]=st.peek();
            }
            st.push(nums2[i]);
        }
        for(int i=0;i<nums1.length;i++){
            nums1[i]=ans[nums1[i]];
        }
        return nums1;

    }
}
