class Solution {
    public int minOperations(int[] nums, int k) {
        int n = nums.length;
        for(int x : nums) k^=x;
        return Integer.bitCount(k);
    }
}