
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] pre = new int[n];

        // Store prerequisites using bitmask
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int total = 1 << n;

        int[] dp = new int[total];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0) continue;

                // Check whether all prerequisites are processed
                if ((mask & pre[i]) == pre[i]) {

                    int nextMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[nextMask] = Math.max(
                        dp[nextMask], profit
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
