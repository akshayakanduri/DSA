class Solution {
    public boolean isPossible(int[] candies, long k,int num){
        int temp=0;
        for(int i=0;i<candies.length;i++){
            int val=candies[i];
            temp=val/num;
            k-=temp;
            if(k<=0){
                return true;
            }
        }
        return false;
    }
    public int maximumCandies(int[] candies, long k) {
        // long sum=0;
        // for(int i=0;i<candies.length;i++){
        //     sum+=candies[i];
        // }
        // if(sum<k){
        //     return 0;
        // }
        int l=1,r=(int)Math.pow(10,7);
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(candies,k,mid)){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return r;
    }
}