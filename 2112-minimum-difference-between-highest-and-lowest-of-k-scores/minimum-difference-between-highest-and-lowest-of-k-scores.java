class Solution {
    public int minimumDifference(int[] nums, int k) {
        int n=nums.length;
        int min=Integer.MAX_VALUE;
        int diff=0;
        Arrays.sort(nums);
        int l=0;
        for(int r=0;r<n;r++){
            if(r-l+1==k){
                diff=Math.abs(nums[r]-nums[l]);
                min=Math.min(diff,min);
                l++;
            }

        }
        return min;
    }
}