import java.util.*;
class Solution {
    public int combinationSum4(int[] nums, int target) {
        int dp[] = new int[target+1];
        Arrays.fill(dp,-1);
        int ans = solve(nums,target,dp);
        return ans;
    }
    public static int solve(int nums[],int t,int[] dp){
        if(t==0){
            return 1;
        }
        if(t<0){
            return 0;
        }
        if(dp[t]!=-1){
            return dp[t];
        }
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            ans += solve(nums,t-nums[i],dp);
        }
        dp[t] = ans;
        return ans;
    }
}