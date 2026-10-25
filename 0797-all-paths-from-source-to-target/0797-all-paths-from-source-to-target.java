class Solution {
    public static void dfs(List<List<Integer>> ans, List<Integer> arr,int s,int target,int graph[][]){
        arr.add(s);
        if(s==target){
            ans.add(new ArrayList<>(arr));
        }else{
            for(int nbr : graph[s]){
                dfs(ans,arr,nbr,target,graph);
            }
        }
        arr.remove(arr.size()-1);
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        dfs(ans,arr,0,graph.length-1,graph);
        return ans;
    }
}