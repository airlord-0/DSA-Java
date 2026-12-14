class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map <Integer,Integer> seen = new HashMap<>();

        for (int i = 0; i<nums.length; i++) {
            int compliment = target - nums[i];

            if (seen.containsKey(compliment)) {
                // return the index of the compliment through the dictionary
                return new int[] {seen.get(compliment),i}; // remember I wanna submit the indices of these
            }
            else {
                seen.put(nums[i],i); // nums[i] is the key and index is the value
            };

        }
        return new int [] {};
    }
}