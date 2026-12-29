class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length;
        int []pref = new int[n+1];
        pref[0] = arr[0];
        for(int i=1;i<=n;i++){
            pref[i] = arr[i-1]^pref[i-1];
        }
        int count = 0;
        for(int i=0;i<=n;i++){
            for(int j=i+1;j<=n;j++){
                if(pref[i]==pref[j]) count+=j-i-1;
            }
        }
        return count;
    }
}