class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int n=nums.length;
        int ans=0,count=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0){
                count++;
            }
            while(count>k){
                if(nums[l]==0){
                    count--;
                }
                l++;
            }
            ans=Math.max(ans,r-l+1);
        }
        return ans;
    }
}