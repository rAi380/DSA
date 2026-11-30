class Solution {
    public static boolean isSubset(int idx,int nums[],int target,int dp[][]){
        if(target==0){
            return true;
        }
        if(idx>=nums.length){
            return false;
        }
        if(nums[idx]==target){
            return true;
        }
        if(dp[idx][target]!=-1){
            return dp[idx][target]==1;
        }
        boolean take = false;
        if(nums[idx] <= target) {
            take = isSubset(idx + 1, nums, target - nums[idx], dp);
        }
        boolean notTake = isSubset(idx+1,nums,target,dp);
        dp[idx][target] = (take || notTake) ? 1: 0;
        return dp[idx][target]==1;
    }
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for(int i=0;i<nums.length;i++){
            totalSum+=nums[i];
        }
        if(totalSum%2!=0){
            return false;
        }
        int dp[][] = new int[nums.length][(totalSum/2)+1];
        for(int i=0;i<nums.length;i++){
            Arrays.fill(dp[i],-1);
        }
        if(isSubset(0,nums,totalSum/2,dp)){
            return true;
        }
        return false;
    }
}