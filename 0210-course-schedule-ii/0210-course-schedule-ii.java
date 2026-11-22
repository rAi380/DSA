class Solution {
    public static boolean dfs(ArrayList<ArrayList<Integer>> adj,boolean visited[],boolean path[],Stack<Integer> stack,int src){
        visited[src] = true;
        path[src] = true;
        for(int nbr : adj.get(src)){
            if(!visited[nbr]){
                if(dfs(adj,visited,path,stack,nbr)){
                    return true;
                }
            }else if(path[nbr]){
                return true;
            }
        }
        path[src] = false;
        stack.add(src);
        return false;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];
            adj.get(v).add(u);
        }
        boolean visited[] = new boolean[numCourses];
        boolean path[] = new boolean[numCourses];
        Stack<Integer> stack = new Stack<>();
        int arr[] = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            if(!visited[i]){
                if(dfs(adj,visited,path,stack,i)){
                    return new int[0];
                }
            }
        }
        int k = 0;
        while(!stack.isEmpty()){
            arr[k++] = stack.pop();
        }
        return arr;
    }
}