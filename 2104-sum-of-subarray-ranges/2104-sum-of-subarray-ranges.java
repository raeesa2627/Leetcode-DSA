
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMin(nums);
    }

    private long sumMax(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        // Previous greater element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next greater or equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;
            sum += (long) nums[i] * l * r;
        }

        return sum;
    }

    private long sumMin(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        java.util.Stack<Integer> st = new java.util.Stack<>();

        // Previous smaller element
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        st.clear();

        // Next smaller or equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;
            sum += (long) nums[i] * l * r;
        }

        return sum;
    }
}
