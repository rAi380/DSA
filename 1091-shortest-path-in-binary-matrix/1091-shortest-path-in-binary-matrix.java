class Solution {
    public static int bfs(int grid[][],boolean visited[][],int delRow[],int delCol[],int r,int c){
        int n = grid.length;
        int m = grid[0].length;
        if (grid[0][0] == 1 || grid[n-1][m-1] == 1) {
            return -1;
        }
        Queue<Pair> q = new LinkedList<>();
        visited[r][c] = true;
        q.add(new Pair(r,c));
        int count = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                Pair node = q.poll();
                int row = node.row;
                int col = node.col;
                if(row==n-1 && col==m-1){
                    return count;
                }
                for(int i=0;i<8;i++){
                    int newRow = row + delRow[i];
                    int newCol = col + delCol[i];
                    if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && !visited[newRow][newCol] && grid[newRow][newCol]==0){
                    visited[newRow][newCol] = true;
                    q.add(new Pair(newRow,newCol));

                }
            }
               
            }
             count++;
        }
        return -1;
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean visited[][] = new boolean[n][m];
        int delRow[] = {-1, -1, -1, 0, 0, 1, 1, 1};
        int delCol[] = {-1,  0,  1,-1, 1,-1, 0, 1};
        return bfs(grid,visited,delRow,delCol,0,0);
    }
}
class Pair{
    int row;
    int col;
    public Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}