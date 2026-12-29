class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int mxP = Integer.MIN_VALUE;
        int pre = 1, suff = 1;
        for(int i = 0; i<n; i++){
            if(pre == 0) pre = 1;
            if(suff == 0) suff = 1;
            pre *= nums[i];
            suff *= nums[n-i-1];

            mxP = Math.max(mxP, Math.max(pre,suff));
        }
        return mxP;
    }
}