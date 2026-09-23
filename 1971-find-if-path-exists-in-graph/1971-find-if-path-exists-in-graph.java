class Solution {
    public static boolean dfs(ArrayList<ArrayList<Integer>> adj,boolean visited[],int s, int d){
        visited[s] = true;
        if(s==d){
            return true;
        }
        for(int nbr : adj.get(s)){
            if(!visited[nbr]){
                if(dfs(adj,visited,nbr,d)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean visited[] = new boolean[n];
        return dfs(adj,visited,source,destination);
    }
}