class Solution {
    public int[][] reconstructQueue(int[][] people) {
        int n = people.length;
        Arrays.sort(people, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }
            return b[0] - a[0];
        });
        List<int[]> q = new ArrayList<>();
        for (int[] x : people) {
            q.add(x[1], x);
        }
        return q.toArray(new int[n][2]);
    }
}