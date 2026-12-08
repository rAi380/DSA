class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums,target,0,0);
    }
    public static int solve(int nums[],int target,int idx,int sum){
        if(idx==nums.length){
            if(target==sum){
                return 1;
            }
            return 0;
        }
        int plus = solve(nums,target,idx+1,sum+nums[idx]);
        int minus = solve(nums,target,idx+1,sum-nums[idx]);
        return plus + minus;
    }
}