class Solution {
    public static boolean bfs(ArrayList<ArrayList<Integer>> adj,int color[],int s){
        Queue<Integer> q = new LinkedList<>();
        color[s] = 0;
        q.add(s);
        while(!q.isEmpty()){
            int node = q.poll();
            for(int nbr : adj.get(node)){
                if(color[nbr]==-1){
                    color[nbr] = 1 - color[node];
                    q.add(nbr);
                }else if(color[nbr]==color[node]){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int V = graph.length;
        int color[] = new int[V];
        Arrays.fill(color,-1);
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                adj.get(i).add(graph[i][j]);
            }
        }
        for(int i=0;i<V;i++){
            if(color[i]==-1){
                if(!bfs(adj,color,i)){
                    return false;
                }
            }
        }
        return true;
    }
}