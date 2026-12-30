class Solution {
    public long wonderfulSubstrings(String word) {
        long ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int mask = 0;
        map.put(0, 1);
        for (int idx = 0; idx < word.length(); idx++) {
            int binary = 1 << (word.charAt(idx) - 'a');
            mask ^= binary;
            ans += map.getOrDefault(mask, 0);
            for (int i = 1; i <= 512; i *= 2) {
                ans += map.getOrDefault(mask ^ i, 0);
            }
            map.put(mask, map.getOrDefault(mask, 0) + 1);
        }
        return ans;
    }
}
