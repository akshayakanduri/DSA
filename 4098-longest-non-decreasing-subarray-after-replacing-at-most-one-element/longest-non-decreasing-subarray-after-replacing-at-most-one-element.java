class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n-1] = 1;

        // Calculate non-decreasing lengths from left
        for(int i = 1; i < n; i++){
            if(nums[i] >= nums[i-1]){
                left[i] = left[i-1] + 1;
            }else{
                left[i] = 1;
            }
        }

        // Calculate non-decreasing lengths from right
        for(int i = n-2; i >= 0; i--){
            if(nums[i] <= nums[i+1]){
                right[i] = right[i+1] + 1;
            }else{
                right[i] = 1;
            }
        }

        int max = 1;

        // Try replacing each element
        for(int i = 0; i < n; i++){

            int l = 0;
            int r = 0;

            if(i > 0){
                l = left[i-1];
            }

            if(i < n-1){
                r = right[i+1];
            }

            // Extend either left or right subarray
            max = Math.max(max, Math.max(l, r) + 1);

            // Combine both subarrays if possible
            if(i > 0 && i < n-1 && nums[i-1] <= nums[i+1]){
                max = Math.max(max, l + r + 1);
            }
        }

        return max;
    }
}