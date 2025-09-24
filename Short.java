import java.util.*;

public class ShortestPathObstacles {
    public int shortestPath(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        if (m == 1 && n == 1) return 0;

        boolean[][][] visited = new boolean[m][n][k + 1];
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0, k});
        visited[0][0][k] = true;

        int steps = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;
            for (int i = 0; i < size; i++) {
                int[] curr = queue.poll();
                int x = curr[0], y = curr[1], rem = curr[2];

                for (int[] d : dirs) {
                    int nx = x + d[0], ny = y + d[1];
                    if (nx < 0 || nx >= m || ny < 0 || ny >= n) continue;

                    if (nx == m - 1 && ny == n - 1) return steps;

                    int nextRem = rem - grid[nx][ny];
                    if (nextRem >= 0 && !visited[nx][ny][nextRem]) {
                        visited[nx][ny][nextRem] = true;
                        queue.offer(new int[]{nx, ny, nextRem});
                    }
                }
            }
        }
        return -1;
    }

    // Quick test
    public static void main(String[] args) {
        ShortestPathObstacles sol = new ShortestPathObstacles();
        int[][] grid = {
            {0,0,0},
            {1,1,0},
            {0,0,0},
            {0,1,1},
            {0,0,0}
        };
        System.out.println(sol.shortestPath(grid, 1)); // Output: 6
    }
}
