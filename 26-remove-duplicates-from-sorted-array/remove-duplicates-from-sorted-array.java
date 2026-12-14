class Solution {
    public int removeDuplicates(int[] nums) {
        int insert = 1; 

        for (int i =1; i<nums.length; i++) {
            if (nums[i] != nums[i-1]) {
                nums[insert] = nums[i];
                insert++; // insert keeps track of the position of the unique numbers stretch
            }
        }
        return insert;
    }
}