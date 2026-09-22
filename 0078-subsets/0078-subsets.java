class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(ans,arr,nums,0);
        return ans;
    }
    public static void solve(List<List<Integer>> ans,List<Integer> arr,int nums[],int idx){
        if(idx==nums.length){
            ans.add(new ArrayList<>(arr));
            return;
        }
        arr.add(nums[idx]);
        solve(ans,arr,nums,idx+1);
        arr.remove(arr.size()-1);
        solve(ans,arr,nums,idx+1);

    }
}