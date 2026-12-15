
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Check whether this is the top-left corner
                if (land[i][j] == 1 &&
                    (i == 0 || land[i - 1][j] == 0) &&
                    (j == 0 || land[i][j - 1] == 0)) {

                    int bottom = i;
                    int right = j;

                    // Find bottom-right corner
                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {
                        right++;
                    }

                    result.add(new int[]{i, j, bottom, right});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
