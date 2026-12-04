class Solution {
    public static int solve(int i,int j,String a, String b,int dp[][]){
        if(i==a.length()){
            return 0;
        }
        if(j==b.length()){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(a.charAt(i)==b.charAt(j)){
            return dp[i][j] = 1 + solve(i+1,j+1,a,b,dp);
        }
        int first = solve(i+1,j,a,b,dp);
        int second = solve(i,j+1,a,b,dp);
        return dp[i][j]=Math.max(first,second);
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int dp[][] = new int[text1.length()][text2.length()];
        for(int i=0;i<text1.length();i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,0,text1,text2,dp);   
    }
}