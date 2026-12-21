class Solution {
    public int minFlips(int a, int b, int c) {
        int count = 0;
        for(int i = 0 ; i <=31; i++){
            if(((a>>i)&1)==0 && ((b>>i)&1)==0 &&  ((c>>i)&1)==1) count++;
            if(((a>>i)&1)!=((b>>i)&1) &&  ((c>>i)&1)==0) count++;
            if(((a>>i)&1)==1 && ((b>>i)&1)==1 &&  ((c>>i)&1)==0) count+=2;
        }
        return count;
    }
}
