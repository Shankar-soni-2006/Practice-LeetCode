class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] arr = new int[n][2];
        for(int i = 0;i < n; i++){
            arr[i][0] = position[i];
            arr[i][1] = speed[i];
        }
        Arrays.sort(arr,(a,b)->a[0]-b[0]);
        Stack<Double> st = new Stack<>();
        for(int[] x : arr){
            double time = (target-x[0]) / (double) x[1];
            while(!st.isEmpty() && st.peek() <= time) st.pop();
            st.push(time);           
        }
        return st.size();
    }
}