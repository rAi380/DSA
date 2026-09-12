class Solution {
    public static void solve(int n, int k ,int i,List<List<Integer>> ans,List<Integer> arr){
        if(arr.size()==k){
            ans.add(new ArrayList<>(arr));
            return;
        }
        for(int j=i;j<=n;j++){
            arr.add(j);
            solve(n,k,j+1,ans,arr);
            arr.remove(arr.size()-1);

        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(n,k,1,ans,arr);
        return ans;
    }
}