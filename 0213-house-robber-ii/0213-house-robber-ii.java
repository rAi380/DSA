class Solution {
    public int solve(int idx,int end,int nums[],int dp[]){
        if(idx>=end){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int take = nums[idx] + solve(idx+2,end,nums,dp);
        int skip = solve(idx+1,end,nums,dp);
        return dp[idx] = Math.max(take,skip);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1){
            return nums[0];
        }
        int dp1[] = new int[n];
        int dp2[] = new int[n];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        int p1 = solve(0,n-1,nums,dp1);
        int p2 = solve(1,n,nums,dp2);
        return Math.max(p1,p2);
    }
}