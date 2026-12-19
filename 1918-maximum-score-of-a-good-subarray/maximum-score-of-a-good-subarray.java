class Solution {
    public int maximumScore(int[] nums, int k) {
        int l = k, r = k;
        int min = nums[k];
        int max = min;
        while(l > 0 || r < nums.length-1){
            if(l == 0 || (r < nums.length-1 && nums[r+1] > nums[l-1])) r++;
            else l--;
            min = Math.min(min, Math.min(nums[l], nums[r]));
            max = Math.max(max, min * (r-l+1));
        }
        return max;
    }
}