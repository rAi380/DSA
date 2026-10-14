class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        DSU dsu = new DSU(n);
        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            if(!dsu.union(u,v)){
                return new int[]{u,v};
            }
        }
        return new int[]{edges[n-1][0],edges[n-1][1]};
    }
}
class DSU{
    int parent[];
    int rank[];
    public DSU(int V){
        parent = new int[V+1];
        rank = new int[V+1];
        for(int i=0;i<V+1;i++){
            parent[i] = i;
        }
    }
    public int find(int x){
        if(x==parent[x]){
            return parent[x];
        }
        parent[x] = find(parent[x]);
        return parent[x];
    }
    public boolean union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);
        if(rootA==rootB){
            return false;
        }
        if(rank[rootA]>rank[rootB]){
            parent[rootB] = rootA;
        }else if(rank[rootA]<rank[rootB]){
            parent[rootA] = rootB;
        }else{
            parent[rootA] = rootB;
            rank[rootB]++;
        }
        return true;
    }
}