import java.util.Stack;

class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!st.isEmpty()) {
                char lt = st.peek();
                if (Math.abs(c - lt) == 1 || Math.abs(c - lt) == 25) {
                    st.pop();
                    continue;
                }
            }
            st.push(c);
        }
        StringBuilder ans = new StringBuilder();
        for (char ch : st) {
            ans.append(ch);
        }
        return ans.toString();
    }
}