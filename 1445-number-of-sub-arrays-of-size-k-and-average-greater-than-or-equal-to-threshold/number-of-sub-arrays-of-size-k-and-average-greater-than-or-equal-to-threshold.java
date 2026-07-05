class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length,l=0,count=0;
        int temp=0;
        for(int r=0;r<n;r++){
            temp+=arr[r];
            if(r-l==k){
                temp-=arr[l];
                l++;
            }
            if(r-l+1==k){
                int avg=temp/k;
                if(avg>=threshold){
                    count++;
                }
            }
        }
        return count;

    }
}