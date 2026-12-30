class Solution {
    public long wonderfulSubstrings(String word) {
        long ans = 0;
        int[] newB = new int[1024];
        int mask = 0;
        newB[0] = 1;
        for(int idx=0; idx<word.length(); idx++) {
            int binary = 1 << (word.charAt(idx) - 'a');
            mask ^= binary;
            ans += newB[mask];
            for(int i=1; i<=512; i*=2) {
                ans += newB[mask ^ i];
            }
            newB[mask]++;
        }
        return ans;
    }
}