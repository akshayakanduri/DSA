class Solution {
    public int arrayPairSum(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int l=0,k=2;
        int min=0;
        for(int r=0;r<n;r++){
            if(r-l==k){
                l=l+2;
            }
            if(r-l+1==k){
                min+=Math.min(nums[l],nums[r]);
            }
        }
        return min;
    }
}