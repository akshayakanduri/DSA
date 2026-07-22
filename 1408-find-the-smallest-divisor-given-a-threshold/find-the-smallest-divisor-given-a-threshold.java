class Solution {
    public boolean isPossible(int[] nums, int threshold,int k){
        int sum=0;
        for(int j=0;j<nums.length;j++){
            sum=nums[j]/k;
            if(nums[j]%k!=0){
                sum++;
            }
            threshold-=sum;
            if(threshold<0){
                return false;
            }
        }
        return true;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int l=1;
        int r=1000000;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(nums,threshold,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}