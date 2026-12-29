class Solution {
    public int minCost(int n, int[] cuts) {
        int c = cuts.length;

        Arrays.sort(cuts);

        int[] arr = new int[c + 2];
        arr[0] = 0;
        arr[c + 1] = n;

        for (int i = 0; i < c; i++) {
            arr[i + 1] = cuts[i];
        }

        int[][] dp = new int[c + 2][c + 2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(1, c, arr, dp);
    }

    public int solve(int i, int j, int[] cuts, int[][] dp) {
        if (i > j) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int min = Integer.MAX_VALUE;

        for (int k = i; k <= j; k++) {

            int cost = cuts[j + 1] - cuts[i - 1]
                     + solve(i, k - 1, cuts, dp)
                     + solve(k + 1, j, cuts, dp);

            min = Math.min(min, cost);
        }

        return dp[i][j] = min;
    }
}