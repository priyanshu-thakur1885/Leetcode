class Solution {
    public int islandPerimeter(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < cols ; j++){
                if(grid[i][j]==1){
                    return dfs(grid, i, j);
                }
            }
        }
        return 0;
    }

    public int dfs(int[][] grid, int r, int c){
        int rows = grid.length;
        int cols = grid[0].length;

        if(r < 0 || c < 0 || r >= rows || c >= cols || grid[r][c]==0){
            return 1;
        }

        if(grid[r][c] == 2){
            return 0;
        }

        // Mark visited
        grid[r][c] = 2;

        int perimeter = 0;

        perimeter+=dfs(grid, r-1, c);
        perimeter+=dfs(grid, r, c-1);
        perimeter+=dfs(grid, r+1, c);
        perimeter+=dfs(grid, r, c+1);
        return perimeter;
    }
}