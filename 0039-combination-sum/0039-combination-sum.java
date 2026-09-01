class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> arr = new ArrayList<>();
        List<Integer> a = new ArrayList<>();
        findCombination(arr,a,target,0,candidates);
        return arr;

    }
    public static void findCombination(List<List<Integer>> arr, List<Integer> a,int target,int idx,int candidates[]){
        if(target==0){
            arr.add(new ArrayList<>(a));
            return;
        }
        if(idx==candidates.length){
            return;
        }
        if(candidates[idx]<=target){
            a.add(candidates[idx]);
            findCombination(arr,a,target-candidates[idx],idx,candidates);
            a.remove(a.size()-1);
        }
        findCombination(arr,a,target,idx+1,candidates);
        
    }
}