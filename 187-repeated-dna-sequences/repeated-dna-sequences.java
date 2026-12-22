class Solution {
    public int check(char ch) {
        if (ch == 'A') return 0;
        else if (ch == 'C') return 1;
        else if (ch == 'G') return 2;
        else return 3;
    }

    public List<String> findRepeatedDnaSequences(String s) {
        List<String> ans = new ArrayList<>();
        int n = s.length();
        if (n <= 10) return ans;
        int mask = (1 << 20) - 1;
        int x = 0;
        Set<Integer> seen = new HashSet<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < 10; i++) {
            x = (x << 2) | check(s.charAt(i));
        }
        seen.add(x);
        for (int i = 10; i < n; i++) {
            x = ((x << 2) & mask) | check(s.charAt(i));
            if (!seen.add(x) && set.add(x)) {
                ans.add(s.substring(i - 9, i + 1));
            }
        }
        return ans;
    }
}
