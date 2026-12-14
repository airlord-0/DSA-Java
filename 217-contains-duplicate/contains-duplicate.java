class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set <Integer> seen = new HashSet<>();

        for (int num : nums) { // here num give me the element itself not the index
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}