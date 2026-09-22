import java.util.*;
class Solution {
    // public int fib(int n) {
    //     int a = 0;
    //     int b = 1;
    //     int c = 0;
    //     for(int i=1;i<=n;i++){
    //         if(i==0){
    //             c=0;
    //         }else if(i==1){
    //             c=1;
    //         }else{
    //             c = a+b;
    //             a = b;
    //             b = c;
    //         }
    //     }
    //     return c;
    // }
    // public static int solve(int n, int dp[]){
    //     if(n<2){
    //         return n;
    //     }
    //     if(dp[n]!=-1){
    //         return dp[n];
    //     }
    //     int a = solve(n-1,dp);
    //     int b = solve(n-2,dp);
    //     dp[n] = a+b;
    //     return a+b;
    // }
    public int fib(int n){
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        return solve(n,dp);
    }
    public static int solve(int n, int dp[]){
        if(n<=1){
            return n;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        return dp[n] = solve(n-1,dp) + solve(n-2,dp);
    }
}