class Solution {
    public boolean isPossible(int bloomDay[],int m,int k,int num){
        int n=bloomDay.length;
        int took=0;
        for(int i=0;i<n;i++){
            if(bloomDay[i]<=num){
                took++;
            }else{
                took=0;
            }
            if(took==k){
                m--;
                took=0;
                if(m==0){
                    return true;
                }
            }
        }
        return false;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        if(n<(long)m*k){
            return -1;
        }
        int l=1,r=(int)Math.pow(10,9);
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(bloomDay,m,k,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}