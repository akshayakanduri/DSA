class Solution {
    public int maximumCount(int[] nums) {
        int count1=firstzero(nums);//3
        int count2=nums.length-firstone(nums);//5
        int ans=Math.max(count1,count2);
        return ans;
    }
    public int firstone(int nums[]){
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]>=1){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
    public int firstzero(int nums[]){
        int l=0,r=nums.length-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]>=0){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}