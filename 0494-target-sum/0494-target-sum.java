class Solution {
    public static int solve(int idx,int sum,int nums[],int target,int dp[][]){
        if(idx==nums.length){
            if(target==sum){
                return 1;
            }
            return 0;
        }
        if(dp[idx][sum+1000]!=-1){
            return dp[idx][sum+1000];
        }
        int add = solve(idx+1,sum+nums[idx],nums,target,dp);
        int sub = solve(idx+1,sum-nums[idx],nums,target,dp);
        return dp[idx][sum+1000] = add + sub;
    }
    public int findTargetSumWays(int[] nums, int target) {
        int dp[][] = new int[nums.length][2001];
        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,0,nums,target,dp);
    }
}