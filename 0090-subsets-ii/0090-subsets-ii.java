import java.util.*;
class Solution {
    public static void solve(List<List<Integer>> ans, List<Integer> arr,int i,int[] nums){
        if(i==nums.length){
            if(!ans.contains(arr)){
                ans.add(new ArrayList<>(arr));
            }
            return;
        }
        arr.add(nums[i]);
        solve(ans,arr,i+1,nums);
        arr.remove(arr.size()-1);
        solve(ans,arr,i+1,nums);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(ans,arr,0,nums);
        return ans;

    }
}