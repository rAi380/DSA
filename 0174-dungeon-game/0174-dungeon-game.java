class Solution {
    public int calculateMinimumHP(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int dp[][] = new int[n+1][m+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j] = -1;
            }
        }
        return solve(grid,0,0,dp);
    }

    public static int solve(int grid[][],int row, int col,int dp[][]){
        if(row>=grid.length || col>=grid[0].length){
            return Integer.MAX_VALUE;
        }
        if(row==grid.length-1 && col==grid[0].length-1){
            return Math.max(1,(-1 *grid[row][col]) + 1);
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        int down = solve(grid,row+1,col,dp);
        int right = solve(grid,row,col+1,dp);
        int min = Math.min(down,right);
        min = min - grid[row][col];
        return dp[row][col] = Math.max(1,min);
    }
}