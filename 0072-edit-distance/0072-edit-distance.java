class Solution {
    public static int solve(int i,int j, String a, String b,int dp[][]){
        int n = a.length();
        int m = b.length();
        if(i==n){
            return m-j;
        }
        if(j==m){
            return n-i;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(a.charAt(i)==b.charAt(j)){
            return dp[i][j] = solve(i+1,j+1,a,b,dp);
        }
        int insert = 1 + solve(i,j+1,a,b,dp);
        int delete = 1 + solve(i+1,j,a,b,dp);
        int replace = 1 + solve(i+1,j+1,a,b,dp);
        return dp[i][j] = Math.min(insert,Math.min(delete,replace));
    }
    public int minDistance(String word1, String word2) {
        int dp[][] = new int[word1.length()][word2.length()];
        for(int i=0;i<word1.length();i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,0,word1,word2,dp);
    }
}