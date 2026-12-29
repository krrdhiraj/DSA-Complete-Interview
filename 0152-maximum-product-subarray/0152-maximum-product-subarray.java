class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int mxP = Integer.MIN_VALUE;

        for(int i = 0; i<n; i++){
            int currP = 1;
            for(int j = i; j<n; j++){
                currP *= nums[j];
                mxP = Math.max(mxP, currP);
            }
            mxP = Math.max(mxP, currP);
        }
        return mxP;
    }
}