import java.util.*;
class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        HashSet<Integer> arr = new HashSet<>();
        ArrayList<Integer> a = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            arr.add(nums[i]);
            min = Math.min(nums[i],min);
            max = Math.max(nums[i],max);
        }
        for(int i=min;i<=max;i++){
            if(!arr.contains(i)){
                a.add(i);
            }
        }
        return a;
    }
}