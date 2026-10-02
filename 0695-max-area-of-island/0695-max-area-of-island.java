class Solution {
    public static int bfs(int grid[][],boolean visited[][],int delRow[],int delCol[],int r, int c){
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        visited[r][c] = true;
        q.add(new Pair(r,c));
        int size = 1;
        while(!q.isEmpty()){
            Pair node = q.poll();
            int row = node.row;
            int col = node.col;
            for(int i=0;i<4;i++){
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && grid[newRow][newCol]==1 && !visited[newRow][newCol]){
                    visited[newRow][newCol] = true;
                    q.add(new Pair(newRow,newCol));
                    size++;
                }
            }
        }
        return size;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean visited[][] = new boolean[n][m];
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        int max = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    max = Math.max(max,bfs(grid,visited,delRow,delCol,i,j));   
                }
            }
        }
        return max;
    }
}
class Pair{
    int row;
    int col;
    public Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}