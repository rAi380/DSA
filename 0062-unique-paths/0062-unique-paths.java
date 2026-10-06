class Solution {
    public static int solve(int row,int col,int n, int m,int dp[][]){
        if(row==n-1 && col==m-1){
            return 1;
        }
        if(row>=n || col>=m){
            return 0;
        }
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        int down = solve(row+1,col,n,m,dp);
        int right = solve(row,col+1,n,m,dp);
        return dp[row][col] = down + right;
    }
    public int uniquePaths(int m, int n) {
        int dp[][] = new int[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        } 
        return solve(0,0,n,m,dp);
    }
}