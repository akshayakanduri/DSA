class Solution {
    public boolean isPossible(int[] nums, int maxOperations,int num){
        int temp=0;
        for(int i=0;i<nums.length;i++){
            int val=nums[i];
                temp=val/num;
                if(val%num!=0){
                    temp++;
                }
            temp--;
            maxOperations-=temp;
            if(maxOperations<0){
                return false;
            }
        }
        
        return true;
    }
    public int minimumSize(int[] nums, int maxOperations) {
        int l=1,r=(int)Math.pow(10,9);
            while(l<=r){
                int mid=l+(r-l)/2;
                if( isPossible(nums,maxOperations,mid)){
                    r=mid-1;
                }else{
                    l=mid+1;
                }
            }
            return l;
    }
}