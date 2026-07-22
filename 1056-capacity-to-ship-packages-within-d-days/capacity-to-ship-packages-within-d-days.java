class Solution {
    public boolean isPossible(int weights[],int days,int num){
        int count=0;
        for(int i=0;i<weights.length;i++){
            int max=weights[i];
            if(max>num){
                return false;
            }
            if(count+max>num){
                days--;
                count=0;
            }
            count+=max;
            if(days==0){
                return false;
            }
        }
        return true;
    }
    public int shipWithinDays(int[] weights, int days) {
        int l=1,r=25*(int)Math.pow(10,6);
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(weights,days,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}