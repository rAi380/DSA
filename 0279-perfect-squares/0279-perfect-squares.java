class Solution {
    public int numSquares(int n) {
        ArrayList<Integer> arr = new ArrayList<>();
        int i = 1;
        while(i*i<=n){
            arr.add(i*i);
            i++;
        }
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        int ans = solve(arr,n,dp);
        return ans;
    }
    public static int solve(ArrayList<Integer> arr,int t,int[] dp){
        if(t==0){
            return 0;
        }
        if(t<0){
            return Integer.MAX_VALUE;
        }
        if(dp[t]!=-1){
            return dp[t];
        }
        int ans = Integer.MAX_VALUE;
        for(int elem : arr){
            int result = solve(arr,t-elem,dp);
            
            if(result!=Integer.MAX_VALUE){
                ans = Math.min(ans,1 + result);
            }
        }
        if(ans==Integer.MAX_VALUE){
            return -1;
        }
        dp[t] = ans;
        return ans;
    }
}