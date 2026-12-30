class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islandCount = 0;
        for(int i = 0; i < rows; i++)
        {
            for(int j = 0; j < cols; j++)
            {
                if(grid[i][j]== '1' && !visited[i][j])
                {
                    DFS(grid, i, j, visited);
                    islandCount++;
                }     
            }
        }
        return islandCount;
    }
    public void DFS(char[][] grid, int row, int col, boolean [][]visited)
    {
        int n = grid[0].length;
        int m = grid.length;
        if(row < 0 || row > m-1 || col < 0 || col > n-1)
        {
            return;
        }
        if(grid[row][col] == '0' || visited[row][col])
        {
            return;
        }
        visited[row][col] = true;
        DFS(grid, row-1, col, visited);
        DFS(grid, row+1, col, visited);
        DFS(grid, row, col-1, visited);
        DFS(grid, row, col+1, visited);
        

    }
}
