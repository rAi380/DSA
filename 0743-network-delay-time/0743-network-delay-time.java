class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // write your code here
        List<List<Edge>> adj = new ArrayList<>();
        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<times.length;i++){
            int u = times[i][0];
            int v = times[i][1];
            int wt = times[i][2];
            adj.get(u).add(new Edge(v,wt));
        }
        int distance[] = new int[n+1];
        Arrays.fill(distance,Integer.MAX_VALUE);
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->a.dist - b.dist);
        distance[k] = 0;
        pq.add(new Pair(k,distance[k]));
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int u = curr.node;
            int du = curr.dist;
            if(du>distance[u]){
                continue;
            }
            for(Edge edge : adj.get(u)){
                int v = edge.v;
                int wt = edge.wt;
                if(du + wt < distance[v]){
                    distance[v] = du + wt;
                    pq.offer(new Pair(v,distance[v]));
                }
            }
        }
        int ans = 0;
        for(int i=1;i<distance.length;i++){
            if(distance[i]==Integer.MAX_VALUE){
                return -1;
            }
            ans = Math.max(ans,distance[i]);
        }
        return ans;
    }
}
class Pair{
    int node;
    int dist;
    public Pair(int node, int dist){
        this.node = node;
        this.dist = dist;
    }
}
class Edge{
    int v;
    int wt;
    public Edge(int v, int wt){
        this.v = v;
        this.wt = wt;
    }
}