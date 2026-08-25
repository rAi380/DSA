import java.util.*;
class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
        }
        int multiple = k;
        while(hs.contains(multiple)){
            multiple+=k;
        }
        return multiple;
    }
}