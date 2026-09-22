class Solution {
    public int uniquePathsWithObstacles(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int dp[][] = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(m,n,0,0,grid,dp);
    }
    public static int solve(int m,int n,int i,int j,int[][] grid,int dp[][]){
        if(i>m-1 || j>n-1){
            return 0;
        }
        if(grid[i][j]==1){
            return 0;
        }
        if(i==m-1 && j==n-1){
            return 1;
        }
        
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        
        int down = solve(m,n,i+1,j,grid,dp);
        int right = solve(m,n,i,j+1,grid,dp);
        return dp[i][j] = down + right;
    }
}