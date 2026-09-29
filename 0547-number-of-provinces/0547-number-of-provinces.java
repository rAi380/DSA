class Solution {
    public static void dfs(ArrayList<ArrayList<Integer>> arr, boolean visited[],int s){
        visited[s] = true;
        for(int nbr : arr.get(s)){
            if(!visited[nbr]){
                visited[nbr] = true;
                dfs(arr,visited,nbr);
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        int V = isConnected[0].length;
        for(int i=0;i<V;i++){
            arr.add(new ArrayList<>());
        }
        boolean visited[] = new boolean[V];
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[0].length;j++){
                if(isConnected[i][j]==1 && i!=j){
                    arr.get(i).add(j);
                }
            }
        }
        int count = 0;
        for(int i=0;i<V;i++){
            if(!visited[i]){
                dfs(arr,visited,i);
                count++;
            }
        }
        return count;
    }
}