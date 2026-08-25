class Solution {
    public int missingMultiple(int[] nums, int k) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=1;i<=nums.length+1;i++){
            arr.add(k*i);
        }
        for(int i=0;i<nums.length;i++){
            if(arr.contains(nums[i])){
                arr.remove(Integer.valueOf(nums[i]));
            }
        }
        return arr.get(0);
    }
}