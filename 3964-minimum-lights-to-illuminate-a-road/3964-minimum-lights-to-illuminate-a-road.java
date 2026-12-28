class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int coverage = 0;
        boolean[] visible = new boolean[n];

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            visible[i] = coverage > 0;
        }

        int i = 0;

        while (i < n) {
            if (visible[i]) {
                i++;
            } else {
                int pos = Math.min(n - 1, i + 1);
                count++;

                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        return count;
    }
}
