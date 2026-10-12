class Solution {
    public static void solve(List<List<Integer>> ans, List<Integer> arr,int idx,int nums[]){
        if(idx==nums.length){
            if(arr.size()>=2 && check(arr)){
                ans.add(new ArrayList<>(arr));
            }
            return;
        }
        
        arr.add(nums[idx]);
        solve(ans,arr,idx+1,nums);
        arr.remove(arr.size()-1);
        solve(ans,arr,idx+1,nums);
    }
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        HashSet<Integer> hs = new HashSet<>();
        solve(ans,arr,0,nums);
        return new ArrayList<>(new LinkedHashSet<>(ans));
    }
    public static boolean check(List<Integer> arr){
        for(int i=1;i<arr.size();i++){
            if(arr.get(i)<arr.get(i-1)){
                return false;
            }
        }
        return true;
    }
}