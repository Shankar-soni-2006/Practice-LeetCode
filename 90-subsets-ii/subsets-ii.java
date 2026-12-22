class Solution {
    public void getSubset(int[] nums, List<List<Integer>> ans){
        int n = nums.length;
        for(int i = 0 ;i<(1 << n); i++){
            List<Integer> temp = new ArrayList<>();
            for(int j =0; j < n; j++){
                if((i&(1<<j))!=0) temp.add(nums[j]);
            }
            if(!ans.contains(temp)) ans.add(temp);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Arrays.sort(nums);
        getSubset(nums, ans);
        return ans;
    }
}        