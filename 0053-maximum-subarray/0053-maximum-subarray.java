class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;

        int sm = nums[0], currSm = nums[0];

        for(int i = 1; i<n; i++){
            currSm = Math.max(currSm + nums[i], nums[i]);
            sm = Math.max(sm, currSm);
        }
        return sm;
    }
}