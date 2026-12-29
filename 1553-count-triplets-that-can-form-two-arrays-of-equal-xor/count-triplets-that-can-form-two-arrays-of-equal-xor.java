class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length;
        int cnt = 0;
        int[] pref = new int[n];
        pref[0] = arr[0];
        for(int i = 1; i < n; i++){
           pref[i] = arr[i] ^ pref[i-1];
        }
        for(int i = 0;i <n; i++){
            for(int j = i+1; j<n; j++){
                for(int k = j; k <n; k++){
                    int a = (i==0) ? pref[j-1] : pref[j-1] ^ pref[i-1];
                    int b = pref[k] ^ pref[j-1];
                    if(a==b) cnt++;
                }
            }
        }
        return cnt;
    }
}