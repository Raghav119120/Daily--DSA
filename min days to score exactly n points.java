//lc 4050 t.c ->O(n root n) s.c ->O(n)
class Solution {
    // private int dp[];
    public int minDays(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;

        for (int cur = 1; cur <= n; cur++) {
            for (int i = 1; ; i++) {
                long x = (long) i * (i + 1) / 2;
                if (x > cur) break;

                int rem = cur - (int) x;
                if (rem == 0) {
                    dp[cur] = Math.min(dp[cur], i);
                } else {
                    dp[cur] = Math.min(dp[cur], i + 1 + dp[rem]);
                }
            }
        }
        return dp[n];
    }
}
