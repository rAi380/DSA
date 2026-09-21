class Solution {
    public int coinChange(int[] coins, int amount) {
        int dp[] = new int[amount+1];
        Arrays.fill(dp,-1);
        int ans = solve(coins,amount,dp);
        if(ans==Integer.MAX_VALUE){
            return -1;
        }else{
            return ans;
        }
    }
    public static int solve(int coins[], int t,int[] dp){
        if(t==0){
            return 0;
        }
        if(t<0){
            return Integer.MAX_VALUE;
        }
        int ans = Integer.MAX_VALUE;
        if(dp[t]!=-1){
            return dp[t];
        }
        for(int i=0;i<coins.length;i++){
            int result = solve(coins,t-coins[i],dp);
            if(result!=Integer.MAX_VALUE){
                ans = Math.min(ans,1 + result);
            }
        }
        return dp[t]=ans;
    }
}