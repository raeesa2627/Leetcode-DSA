
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        // Find the earliest positions matching each prefix of s
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i] = m;
            } else {
                left[i] = j;
                j++;
            }
        }

        // Already a subsequence
        if (left[n - 1] != m) {
            return true;
        }

        // Find the latest positions matching each suffix of s
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        // Try replacing each character of s
        for (int i = 0; i < n; i++) {
            int prefixEnd = (i == 0) ? -1 : left[i - 1];
            int suffixStart = (i == n - 1) ? m : right[i + 1];

            if (prefixEnd + 1 < suffixStart) {
                return true;
            }
        }

        return false;
    }
}
