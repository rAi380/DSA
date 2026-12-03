class Solution {
    public int change(int amount, int[] coins) {
        int dp[][] = new int[amount+1][coins.length];
        for(int i=0;i<=amount;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(amount,coins,0,dp);
    }
    public static int solve(int target,int coins[],int idx,int dp[][]){
        if(target==0){
            return 1;
        }
        if(target<0){
            return 0;
        }
        if(idx==coins.length){
            return 0;
        }
        if(dp[target][idx]!=-1){
            return dp[target][idx];
        }
        int take = solve(target-coins[idx],coins,idx,dp);
        int notTake = solve(target,coins,idx+1,dp);
        return dp[target][idx]=take + notTake;
    }
}