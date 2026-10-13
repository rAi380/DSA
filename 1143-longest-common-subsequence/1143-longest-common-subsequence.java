class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int dp[][]  = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dp[i][j] = -1;
            }
        }
        return solve(text1,text2,0,0,dp);
    }
    public static int solve(String text1, String text2,int i,int j,int dp[][]){
        if(i==text1.length()){
            return 0;
        }
        if(j==text2.length()){
            return 0;
        }
        if(text1.charAt(i)==text2.charAt(j)){
            return 1 + solve(text1,text2,i+1,j+1,dp);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int first = solve(text1,text2,i+1,j,dp);
        int second = solve(text1,text2,i,j+1,dp);
        return dp[i][j] = Math.max(first,second);
    }
}