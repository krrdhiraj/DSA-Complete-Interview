class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
      
        int maj1 = Integer.MIN_VALUE, count1 = 0;
        int maj2 = Integer.MAX_VALUE, count2 = 0;
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i<n; i++){
            if(nums[i] == maj1){
                count1++;
            }else if(nums[i] == maj2){
                count2++;
            }else if(count1 == 0){
                maj1 = nums[i];
                count1 = 1;
            }else if(count2 == 0){
                maj2 = nums[i];
                count2 = 1;
            }else{
                count1--;
                count2--;
            }
        }
        // verification
        int freq1 = 0, freq2 = 0;
        for(int i = 0; i<n; i++){
            if(nums[i] == maj2)
                freq2++;
            if(nums[i] == maj1)
                freq1++;
        }
        if(freq1 > n/3)
            ans.add(maj1);
        if(freq2 > n/3)
            ans.add(maj2);
        return ans;
    }
}