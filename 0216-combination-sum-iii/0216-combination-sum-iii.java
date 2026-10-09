class Solution {
    public static void solve(List<List<Integer>> ans,List<Integer> arr,int k, int start,int t){
        if(arr.size()==k && t==0){
            ans.add(new ArrayList<>(arr));
            return;
        }
        for(int i=start;i<=9;i++){
            if(i>t){
                break;
            }
            arr.add(i);
            solve(ans,arr,k,i+1,t-i);
            arr.remove(arr.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(ans,arr,k,1,n);
        return ans;
    }
}