class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> ans = new HashSet<>();
        Set<String> set = new HashSet<>();
        int n = s.length();
        for(int i = 0; i+10 <= n; i++){
            if(!set.add(s.substring(i, i+10))) ans.add(s.substring(i, i+10));
        }
        return new ArrayList<>(ans);
    }
}