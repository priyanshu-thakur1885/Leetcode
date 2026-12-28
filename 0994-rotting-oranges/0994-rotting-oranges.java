class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;        
        int cols = grid[0].length;
        
        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;

        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < cols ; j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i, j});
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        int minutes = 0;

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1},{0, 1}};

        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int i = 0 ; i < size ; i++){
                int[] curr = q.poll();

                int row = curr[0];
                int col = curr[1];

                for(int[] dir : directions){
                    int nRow = row + dir[0];
                    int nCol = col + dir[1];

                    if(nRow >= 0 && nRow < rows && nCol >= 0 && nCol < cols && grid[nRow][nCol]==1){
                        grid[nRow][nCol]=2;
                        fresh--;

                        q.offer(new int[]{nRow, nCol});
                    }
                }
            }
            minutes++;
        }        
        if(fresh>0){
            return -1;
        }

        return minutes;
    }
}