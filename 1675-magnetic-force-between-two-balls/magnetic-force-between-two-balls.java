class Solution {
    public boolean isPossible(int position[],int m,int num){
        int prev=position[0];
        m--;
        for(int i=1;i<position.length;i++){
            int val=position[i];
            if(val-prev>=num){
                m--;
                prev=val;
            }
            if(m==0){
                return true;
            }
        }
        return false;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int l=1,r=(int)Math.pow(10,9);
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isPossible(position,m,mid)){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return r;
    }
}