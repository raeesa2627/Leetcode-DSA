
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] sumNums = new long[n + 1];
        long[] sumCost = new long[n + 1];

        // Build prefix sums
        for (int i = 0; i < n; i++) {
            sumNums[i + 1] = sumNums[i] + nums[i];
            sumCost[i + 1] = sumCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        long INF = Long.MAX_VALUE / 4;

        dp[0] = 0;

        for (int j = 1; j <= n; j++) {
            dp[j] = INF;

            for (int i = 0; i < j; i++) {
                long segmentCost =
                    sumNums[j] * (sumCost[j] - sumCost[i]);

                // Extra penalty for a non-final subarray
                if (j < n) {
                    segmentCost +=
                        (long) k * (sumCost[n] - sumCost[j]);
                }

                dp[j] = Math.min(
                    dp[j],
                    dp[i] + segmentCost
                );
            }
        }

        return dp[n] + (long) k * sumCost[n];
    }
}
