class Solution {
    public static void bfs(List<List<Integer>> rooms,boolean visited[]){
        Queue<Integer> q = new LinkedList<>();
        visited[0] = true;
        q.add(0);
        while(!q.isEmpty()){
            int node = q.poll();
            for(int nbr : rooms.get(node)){
                if(!visited[nbr]){
                    visited[nbr] = true;
                    q.add(nbr);
                }
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean visited[] = new boolean[rooms.size()];
        bfs(rooms,visited);
        int l = 0;
        for(int i=0;i<visited.length;i++){
            if(visited[i]==true){
                l++;
            }
        }
        if(l==rooms.size()){
            return true;
        }
        return false;
    }
}