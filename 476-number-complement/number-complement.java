class Solution {
    public int findComplement(int num) {
        if(num == 0) return 1;
        int len = Integer.toBinaryString(num).length();
        return num ^ ((1<<len)-1);
    }
}