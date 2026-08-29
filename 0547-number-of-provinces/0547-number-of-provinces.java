class Solution {
    public static void bfs(int start, ArrayList<ArrayList<Integer>> arr,int visited[]){
        Queue<Integer> q = new LinkedList<>();
        visited[start] = 1;
        q.add(start);
        while(!q.isEmpty()){
            int node = q.poll();
            for(int neighbor : arr.get(node)){
                if(visited[neighbor]==0){
                    visited[neighbor]=1;
                    q.offer(neighbor);
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        for(int i=0;i<isConnected.length;i++){
            arr.add(new ArrayList<>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[0].length;j++){
                if(isConnected[i][j]==1){
                    arr.get(i).add(j);
                }
            }
        }
        int V = isConnected.length;
        int count = 0;
        int visited[] = new int[V];
        for(int i=0;i<V;i++){
            if(visited[i]==0){
                count++;
                bfs(i,arr,visited);
            }
        }
        return count;
    }
}