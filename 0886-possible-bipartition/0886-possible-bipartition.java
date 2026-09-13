class Solution {
    public static boolean bfs(ArrayList<ArrayList<Integer>> adj, int color[],int s ){
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        color[s] = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            for(int neighbour : adj.get(node)){
                if(color[neighbour]==-1){
                    color[neighbour] = 1 - color[node];
                    q.add(neighbour);
                }else if(color[neighbour]==color[node]){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean possibleBipartition(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        adjList(edges,adj);
        int[] color = new int[n+1];
        Arrays.fill(color,-1);
        for(int i=1;i<=n;i++){
            if(color[i]==-1){
                if(!bfs(adj,color,i)){
                    return false;
                }
            }
        }
        return true;
    }
    public static void adjList(int edges[][], ArrayList<ArrayList<Integer>> adj){
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
    }
}