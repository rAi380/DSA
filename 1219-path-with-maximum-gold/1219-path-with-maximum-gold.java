class Solution {
    public static int solve(int grid[][],boolean visited[][],int row, int col,int sum){
        int n = grid.length;
        int m = grid[0].length;
        if(row<0 ||row>=n || col<0 || col>=m || grid[row][col]==0 || visited[row][col]){
            return sum;
        }
        visited[row][col] = true;
        sum+=grid[row][col];
        
        int down = solve(grid,visited,row+1,col,sum);
        int up = solve(grid,visited,row-1,col,sum);
        int left = solve(grid,visited,row,col-1,sum);
        int right = solve(grid,visited,row,col+1,sum);
        visited[row][col] = false;
        return Math.max(sum,Math.max(Math.max(Math.max(up,down),left),right));
    }
    public int getMaximumGold(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean visited[][] = new boolean[n][m];
        int max = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                max = Math.max(max,solve(grid,visited,i,j,0));
            }
        }
        return max;
    }
}