class Solution {
    static final int INF = 1_000_000;
    static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int maxMinutes = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    boolean[][] onCurrentPath = new boolean[m][n];
                    int minDistToRotten = findShortestPath(grid, r, c, onCurrentPath, 0);
                    if (minDistToRotten >= INF) {
                        return -1;
                    }
                    maxMinutes = Math.max(maxMinutes, minDistToRotten);
                }
            }
        }

        return maxMinutes;
    }
    int findShortestPath(int[][] grid, int r, int c, boolean[][] onCurrentPath, int steps) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) {
            return INF;
        }
        if (grid[r][c] == 0 || onCurrentPath[r][c]) {
            return INF;
        }
        if (grid[r][c] == 2) {
            return steps;
        }
        onCurrentPath[r][c] = true;
        int best = INF;
        for (int[] d : DIRS) {
            int res = findShortestPath(grid, r + d[0], c + d[1], onCurrentPath, steps + 1);
            if (res < best) {
                best = res;
            }
        }
        onCurrentPath[r][c] = false;
        return best;
    }
}