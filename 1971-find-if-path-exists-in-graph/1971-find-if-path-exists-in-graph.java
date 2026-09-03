class Solution {
    public static ArrayList<ArrayList<Integer>> adjList(ArrayList<ArrayList<Integer>> adj,int[][] edges,int n){
        
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return adj;
    }
    public static boolean dfs(boolean[] visited,int s, int d,ArrayList<ArrayList<Integer>> adj){
        visited[s] = true;
        if(s==d){
            return true;
        }
        for(int neighbor : adj.get(s)){
            if(!visited[neighbor]){
                if(dfs(visited,neighbor,d,adj)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        adj = adjList(adj,edges,n);
        boolean visited[] = new boolean[n];
        return dfs(visited,source,destination,adj);
    }
}