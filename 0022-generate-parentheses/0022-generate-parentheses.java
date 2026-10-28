class Solution {
    public static void solve(List<String> ans, String s,int oc,int cc,int n){
        if(oc==n && cc==n){
            ans.add(s);
            return;
        }
        if(oc<n){
            solve(ans,s+"(",oc+1,cc,n);
        }
        if(cc<oc){
            solve(ans,s+")",oc,cc+1,n);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(ans,"",0,0,n);
        return ans;
    }
}