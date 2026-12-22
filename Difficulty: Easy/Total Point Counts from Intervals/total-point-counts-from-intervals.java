class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] res = new int[n];

        for (int[] it : intervals) {
            int l = it[0];
            int r = it[1];
            int c = it[2];

            res[l] += c;

            if (r + 1 < n) {
                res[r + 1] -= c;
            }
        }

        // Calculate prefix sum
        for (int i = 1; i < n; i++) {
            res[i] += res[i - 1];
        }

        return res;
    }
}