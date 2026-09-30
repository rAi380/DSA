class Solution {
    public static int dfs(int grid[][],boolean visited[][],int delRow[],int delCol[],int r, int c){
        visited[r][c] = true;
        int n = grid.length;
        int m = grid[0].length;
        int count = 1;
        for(int i=0;i<4;i++){
            int newRow = r + delRow[i];
            int newCol = c + delCol[i];
            if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && visited[newRow][newCol]==false && grid[newRow][newCol]==1){
                count = count + dfs(grid,visited,delRow,delCol,newRow,newCol);
            }
        }
        return count;

    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean visited[][] = new boolean[n][m];
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        int maxArea = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] && grid[i][j]==1){
                    int area = dfs(grid,visited,delRow,delCol,i,j);
                    maxArea = Math.max(maxArea,area);
                }
            }
        }
        return maxArea;

    }
}