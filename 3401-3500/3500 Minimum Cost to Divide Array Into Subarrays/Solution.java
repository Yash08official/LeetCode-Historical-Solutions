
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i] = minimum cost to divide nums[i...n-1]
        long[] dp = new long[n + 1];

        dp[n] = 0;

        // Process from right to left
        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            // Try every possible ending index
            for (int j = i; j < n; j++) {

                long currentCost =
                    prefixNums[j + 1] *
                    (prefixCost[j + 1] - prefixCost[i]);

                long extraCost =
                    (long) k *
                    (prefixCost[n] - prefixCost[i]);

                long totalCost =
                    currentCost + extraCost + dp[j + 1];

                dp[i] = Math.min(dp[i], totalCost);
            }
        }

        return dp[0];
    }
}
