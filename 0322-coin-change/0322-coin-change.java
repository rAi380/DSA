class Solution {
    public static int solve(int target,int coins[],int idx,int dp[]){
        if(target==0){
            return 0;
        }
        if(target<0){
            return Integer.MAX_VALUE;
        }
        if(dp[target]!=-1){
            return dp[target];
        }
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<coins.length;i++){
            int result = solve(target-coins[i],coins,i,dp);
            if(result!=Integer.MAX_VALUE){
                ans = Math.min(ans,1 + result);
            }

        }
        return dp[target] = ans;
    }
    public int coinChange(int[] coins, int amount) {
        int dp[] = new int[amount+1];
        Arrays.fill(dp,-1); 
        int sol =  solve(amount,coins,0,dp);
        return (sol==Integer.MAX_VALUE) ? -1 : sol;
    }
}