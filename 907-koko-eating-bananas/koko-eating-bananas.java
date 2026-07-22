class Solution {
    public boolean isPossible(int piles[],int h,int k){
        int hours=0;
        for(int i=0;i<piles.length;i++){
            hours=piles[i]/k;
            if(piles[i]%k!=0){
                hours++;
            }
            h-=hours;
            if(h<0){
                return false;
            }
        }
        return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int l=1,r=0;
        for(int i=0;i<piles.length;i++){
            r=Math.max(r,piles[i]);
        }
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(piles,h,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}