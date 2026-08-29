class Solution {
    public static void bfs(int row, int col, int[][] visited,char[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        visited[row][col] = 1;
        q.add(new Pair(row,col));
        while(!q.isEmpty()){
            int r = q.peek().first;
            int c = q.peek().second;
            q.poll();
            if(r-1 >=0 && grid[r-1][c]=='1' && visited[r-1][c]==0){
                visited[r-1][c] = 1;
                q.add(new Pair(r-1,c));
            }

            if(r+1 < n && grid[r+1][c]=='1' && visited[r+1][c]==0){
                visited[r+1][c] = 1;
                q.add(new Pair(r+1,c));
            }

            if(c-1 >=0 && grid[r][c-1]=='1' && visited[r][c-1]==0){
                visited[r][c-1] = 1;
                q.add(new Pair(r,c-1));
            }
            if(c+1 < m && grid[r][c+1]=='1' && visited[r][c+1]==0){
                visited[r][c+1]=1;
                q.add(new Pair(r,c+1));
            }
        }
    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int visited[][] = new int[grid.length][grid[0].length];

        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' && visited[i][j]==0){
                    count++;
                    bfs(i,j,visited,grid);
                }
            }
        }
        return count;
    }
}

class Pair{
    int first;
    int second;
    Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}