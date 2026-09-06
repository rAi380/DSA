class Solution {
    public static boolean bfs(ArrayList<ArrayList<Integer>> arr, int color[], int s){
        Queue<Integer> q = new LinkedList<>();
        color[s] = 0;
        q.add(s);
        while(!q.isEmpty()){
            int node = q.poll();
            for(int neighbour : arr.get(node)){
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
    public boolean isBipartite(int[][] graph) {
        int color[] = new int[graph.length];
        Arrays.fill(color,-1);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            arr.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                arr.get(i).add(graph[i][j]);
            }
        }
        for(int i=0;i<graph.length;i++){
            if(color[i]==-1){
                if(!bfs(arr,color,i)){
                    return false;
                }
            }
        }
        return true;
    }
}