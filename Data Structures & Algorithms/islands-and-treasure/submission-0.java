class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    q.offer(new int[] {i, j});
                }
            }
        }
        // boolean[] visited = new boolean[grid.length][grid[0].length];
        // Arrays.fill(false, visited);
        int[][] directions = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int currRow = curr[0];
            int currCol = curr[1];
            // visited[currRow][currCol] = true;
            for (int i = 0; i < directions.length; i++) {
                int newRow =  currRow + directions[i][0];
                int newCol =  currCol + directions[i][1];
                if (newRow < 0 || newRow >= grid.length || newCol < 0 || newCol >= grid[0].length) {
                    continue;
                }
                int dist = grid[currRow][currCol] + 1;
                if (dist < grid[newRow][newCol]) {
                    grid[newRow][newCol] = dist;
                    q.offer(new int[] {newRow, newCol});
                }
            }
        }

    }
}
