class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=firstocc(nums,target);
        int last=lastocc(nums,target);
        // int ans[]=new int[2];
        int ans[]={first,last};
        return ans;
    }
    public int firstocc(int[] nums, int target){
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]>=target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        if(l>=nums.length){
            return -1;
        }
        if(nums[l]!=target){
            return -1;
        }
        return l;
    }
    public int lastocc(int[] nums, int target){
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]>target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        if(r<0){
            return -1;
        }
        if(nums[r]!=target){
            return -1;
        }
        return r;
    }
}