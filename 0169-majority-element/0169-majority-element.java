class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;

        int maj = 0, count = 0;
        for(int i = 0; i<n; i++){
            if(count == 0){
                maj = nums[i];
                count = 1;
            }else if(maj != nums[i]){
                count--;
            }else{
                count++;
            }
        }
        return maj;
    }
}