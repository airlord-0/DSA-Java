class Solution {
    public int majorityElement(int[] nums) {
        int majority = nums[0];
        int majcount = 0;
        for (int i = 0; i<nums.length; i++) {

            if (nums[i] != majority) {
                majcount--;
                if (majcount ==0) {
                    majority = nums[i];
                }
            }
            if (nums[i] == majority) {
                majcount++;
            }
        }
        return majority;
    }
}