
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest non-decreasing subarray ending at i
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Longest non-decreasing subarray starting at i
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 1;

        // Try replacing each element
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);

            // Extend from the left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend from the right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Connect both sides using one replacement
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}
