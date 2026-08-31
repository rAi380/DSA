import java.util.*;
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        findSubset(res,nums,0,arr);
        return res;
    }

    public static void findSubset(List<List<Integer>> res,int nums[],int idx,List<Integer> arr){
        if(idx==nums.length){
            res.add(new ArrayList<>(arr));
            return;
        }
        arr.add(nums[idx]);
        findSubset(res,nums,idx+1,arr);
        arr.remove(arr.size() - 1);
        findSubset(res,nums,idx+1,arr);
    }
}