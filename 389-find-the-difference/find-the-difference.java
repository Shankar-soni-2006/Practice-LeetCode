class Solution {
    public char findTheDifference(String s, String t) {
        String temp = s.concat(t);
        char c = 0;
        for(int i = 0; i<temp.length(); i++){
            c^=temp.charAt(i);
        }
        return c;
    }
}
