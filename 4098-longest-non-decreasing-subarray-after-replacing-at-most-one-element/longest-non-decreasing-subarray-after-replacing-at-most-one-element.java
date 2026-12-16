class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n<=2) return n;
        
        int prev = 1, curr = 1, ans = 1;

        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                curr++;
            }else{
                // Case 1: Can replace nums[i] to correct previous sequence
                boolean canReplaceRight = (i+1<n && nums[i+1]>=nums[i-1]);
                // Case 2: Can replace nums[i-1] to correct current and earlier
                boolean canReplaceLeft = (i-2>=0 && nums[i]>=nums[i-2]);
                if(canReplaceLeft||canReplaceRight){
                    prev = curr; // Store possible Merge
                }else{
                    prev = 1; // Reset previous streak;
                }
                curr =1;
            }
            ans = Math.max(ans, prev+curr);
        }
        return Math.min(ans, n);
    }
}
