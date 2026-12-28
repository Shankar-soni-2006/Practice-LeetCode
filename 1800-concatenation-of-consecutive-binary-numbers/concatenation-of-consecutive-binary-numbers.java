class Solution {
    public int concatenatedBinary(int n) {
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++){
            sb.append(Integer.toBinaryString(i));
        }
        long res = 0;
        int mod = 1000000007;
        for (int i = 0; i < sb.length(); i++) {
            int bit = sb.charAt(i) - '0';
            res = (res * 2 + bit) % mod;
        }
        return (int) res;
    }
}