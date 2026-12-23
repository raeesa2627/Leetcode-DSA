class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        java.util.Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            ans += (long) (i - last[ch]) * (n - i);

            last[ch] = i;
        }

        return ans;
    }
}
