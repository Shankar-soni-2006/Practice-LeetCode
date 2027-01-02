class Solution {
    public int secondHighest(String s) {
        int ans = -1, curr = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int val = c - '0';
                if (val > curr) {
                    ans = curr;
                    curr = val;
                } else if (val < curr && val > ans) {
                    ans = val;
                }
            }
        }
        return ans;
    }
}
