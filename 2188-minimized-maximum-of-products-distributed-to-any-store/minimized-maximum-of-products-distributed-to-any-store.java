class Solution {
    public boolean isPossible(int n, int[] quantities,int num){
        int temp=0;
        for(int i=0;i<quantities.length;i++){
            int val=quantities[i];
            temp=(val/num);
            if(val%num!=0){
                temp++;
            }
            n-=temp;
            if(n<0){
                return false;
            }
        }
        return true;
    }
    public int minimizedMaximum(int n, int[] quantities) {
        int l=1,r=100000;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(n,quantities,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}