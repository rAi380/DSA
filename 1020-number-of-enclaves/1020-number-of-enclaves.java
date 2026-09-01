class Solution {
    public static void bfs(int grid[][], Queue<Pair> q, int visited[][], int delRow[], int delCol[]){
        int n = grid.length;
        int m = grid[0].length;
        while(!q.isEmpty()){
            Pair p = q.poll();
            int row = p.row;
            int col = p.col;
            for(int i=0;i<4;i++){
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && visited[newRow][newCol]==0 && grid[newRow][newCol]==1){
                    grid[newRow][newCol] = 0;
                    visited[newRow][newCol] = 1;
                    q.add(new Pair(newRow,newCol));
                }
            }
        }
    }
    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int visited[][] = new int[n][m];
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            if(grid[0][i]==1){
                visited[0][i] = 1;
                grid[0][i] = 0;
                q.add(new Pair(0,i));
            }
            if(grid[n-1][i]==1){
                visited[n-1][i] = 1;
                grid[n-1][i] = 0;
                q.add(new Pair(n-1,i));
            }
        }
        for(int i=0;i<n;i++){
            if(grid[i][0]==1){
                visited[i][0] = 1;
                grid[i][0] = 0;
                q.add(new Pair(i,0));
            }
            if(grid[i][m-1]==1){
                visited[i][m-1] = 1;
                grid[i][m-1] = 0;
                q.add(new Pair(i,m-1));
            }
        }
        bfs(grid,q,visited,delRow,delCol);
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }
}
class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}