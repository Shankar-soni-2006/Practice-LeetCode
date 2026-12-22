class Solution {
    // public void getSubset(int idx, List<Integer> temp, List<List<Integer>> ans, int[] nums ){
    //     if(idx == nums.length){
    //         ans.add(new ArrayList<>(temp));
    //         return;
    //     }
    //     temp.add(nums[idx]);
    //     getSubset(idx+1,temp, ans, nums);
    //     temp.remove(temp.size()-1);
    //     getSubset(idx+1,temp,ans, nums);
    // }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int total = 1 << nums.length;
        for(int i = 0; i<total; i++){
            List<Integer> temp = new ArrayList<>();
            for(int j = 0; j < nums.length; j++){
                if((i & (1 << j)) != 0) temp.add(nums[j]);
            }
            ans.add(temp);
        }
        return ans;
    }   
}     