class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int maxLen = 1;

        for (int i = 1; i < n; i++) {
            if (i >= 2 &&
                (long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }

            maxLen = Math.max(maxLen, left[i]);
        }

        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n &&
                (long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = Math.min(n, maxLen + 1);

        for (int i = 1; i < n - 1; i++) {
            long diff = (long) nums[i + 1] - nums[i - 1];

            if (diff % 2 != 0) {
                continue;
            }

            diff /= 2;

            int leftLen = 1;
            int rightLen = 1;

            if (i >= 2 &&
                (long) nums[i - 1] - nums[i - 2] == diff) {
                leftLen = left[i - 1];
            }

            if (i + 2 < n &&
                (long) nums[i + 2] - nums[i + 1] == diff) {
                rightLen = right[i + 1];
            }

            ans = Math.max(ans, leftLen + 1 + rightLen);
        }

        return ans;
    }
}
