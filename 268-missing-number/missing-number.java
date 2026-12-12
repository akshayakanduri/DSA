class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<n;i++){
            hs.add(nums[i]);
        }
        for(int i=0;i<=n;i++){
            if(!hs.contains(i)){
                return i;
            }
        }
        return -1;
    }
}