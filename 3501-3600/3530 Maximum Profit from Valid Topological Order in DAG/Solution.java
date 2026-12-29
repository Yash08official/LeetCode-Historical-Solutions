
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;

        // pre[v] contains all prerequisites of node v
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        // dp[mask] = maximum profit for the processed nodes
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        // Process all possible subsets
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            // Nodes that have not been processed
            int remaining = fullMask ^ mask;

            while (remaining != 0) {

                // Extract the lowest set bit
                int bit = remaining & -remaining;
                int node = Integer.numberOfTrailingZeros(bit);

                // Check whether all prerequisites are processed
                if ((mask & pre[node]) == pre[node]) {

                    int nextMask = mask | bit;

                    int profit = dp[mask] + score[node] * position;

                    dp[nextMask] = Math.max(dp[nextMask], profit);
                }

                remaining ^= bit;
            }
        }

        return dp[fullMask];
    }
}
